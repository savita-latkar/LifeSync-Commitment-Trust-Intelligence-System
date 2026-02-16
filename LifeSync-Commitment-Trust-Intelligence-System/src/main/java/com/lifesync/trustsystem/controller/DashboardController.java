package com.lifesync.trustsystem.controller;

import com.lifesync.trustsystem.service.IssueService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final IssueService issueService;

    public DashboardController(IssueService issueService) {
        this.issueService = issueService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("issues", issueService.findAll());
        return "dashboard";
    }
}
