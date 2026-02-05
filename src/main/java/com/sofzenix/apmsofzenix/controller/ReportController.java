package com.sofzenix.apmsofzenix.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sofzenix.apmsofzenix.service.ReportService;
@Controller
@RequestMapping("/reports")
public class ReportController {

    @Autowired
    private ReportService service;

    @GetMapping("/project-summary")
    public String projectSummary(Model m){
        m.addAttribute("list", service.getProjectSummary());
        return "project-summary";
    }
}


