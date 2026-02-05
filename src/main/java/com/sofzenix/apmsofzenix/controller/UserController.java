package com.sofzenix.apmsofzenix.controller;

import com.sofzenix.apmsofzenix.entity.User;
import com.sofzenix.apmsofzenix.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Controller
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository repo;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("users", repo.findAll());
        return "users";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/users";
    }
}
