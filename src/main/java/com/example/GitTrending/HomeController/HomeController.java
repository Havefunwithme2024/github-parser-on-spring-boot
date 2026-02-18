package com.example.GitTrending.HomeController;
import com.example.GitTrending.ServiceLog.ServiceLogic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.GitTrending.Model.RepositoryModel;
import java.util.List;
@RestController
@RequestMapping("/")
public class HomeController {
    @Autowired
    ServiceLogic serv;
    @GetMapping("/{id}")
    public RepositoryModel get(@PathVariable int id) {
        return serv.getById(id);
    }
    @GetMapping
    public List<RepositoryModel> getall() {
        return serv.fetch();
    }
}
