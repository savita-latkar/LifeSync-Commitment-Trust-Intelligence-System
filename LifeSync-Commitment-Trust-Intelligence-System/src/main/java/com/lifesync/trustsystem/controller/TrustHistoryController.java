package com.lifesync.trustsystem.controller;

import com.lifesync.trustsystem.entity.TrustHistory;
import com.lifesync.trustsystem.service.TrustService;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TrustHistoryController {

    private final TrustService trustService;

    public TrustHistoryController(TrustService trustService) {
        this.trustService = trustService;
    }
    @GetMapping("/trust-history")
    public String viewTrustHistory(Model model) {
        List<TrustHistory> history = trustService.findAll();
        model.addAttribute("history", history);
        return "trust-history";  // matches your template file name
    }

/*
    @GetMapping("/trust-history")
    public String viewHistory(Model model) {
        model.addAttribute("history", trustService.findAll());
        return "trust-history";
    }*/
}
