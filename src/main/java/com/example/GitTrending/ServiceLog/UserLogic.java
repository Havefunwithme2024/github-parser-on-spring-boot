package com.example.GitTrending.ServiceLog;

import com.example.GitTrending.RepositoryLogic.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.GitTrending.Model.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class UserLogic {
    @Autowired
    private UserRepo repo;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    public boolean isuser(String username) {
        return repo.findByUsername(username).isPresent();
    }
    public User register(String username, String rawPassword) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword)); // хэшируем пароль
        return repo.save(user);
    }
    public boolean authenticate(String username, String rawPassword) {
        return repo.findByUsername(username)
                .map(user -> passwordEncoder.matches(rawPassword, user.getPassword()))
                .orElse(false);
    }

}


