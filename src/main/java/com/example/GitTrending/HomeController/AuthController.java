package com.example.GitTrending.HomeController;

import com.example.GitTrending.ServiceLog.UserLogic;
import com.example.GitTrending.Model.User;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.util.List;

@RestController
@RequestMapping("auth/")
public class AuthController {

    @Autowired
    private UserLogic serv;

    @PostMapping("/register")
    public ResponseEntity<Void> register(@Validated @RequestBody Req req) {
        if (serv.isuser(req.getUsername())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        User user = serv.register(req.getUsername(), req.getPassword());
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/login")
    public ResponseEntity<Void> login(@Validated @RequestBody Req req, HttpServletRequest request) {
        boolean inside = serv.isuser(req.getUsername());
        if (!inside) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        boolean authenticated = serv.authenticate(req.getUsername(), req.getPassword());
        if (!authenticated) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }


        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(
                        req.getUsername(),
                        null,
                        List.of(new SimpleGrantedAuthority("ROLE_USER"))
                );
        SecurityContextHolder.getContext().setAuthentication(authToken);
        HttpSession session = request.getSession(true);
        session.setAttribute("SPRING_SECURITY_CONTEXT", SecurityContextHolder.getContext());

        return ResponseEntity.status(HttpStatus.OK).build();
    }
    @GetMapping("/register")
    public ResponseEntity<String> testegister() {
        return ResponseEntity.ok("Register endpoint is reachable via GET");
    }

    @GetMapping("/login")
    public ResponseEntity<String> testlogin() {
        return ResponseEntity.ok(" endpoint is reachable via GET");
    }




    @Data
    public static class Req {
        String username;
        String password;
    }
}



