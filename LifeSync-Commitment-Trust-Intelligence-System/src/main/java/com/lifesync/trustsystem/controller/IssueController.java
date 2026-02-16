package com.lifesync.trustsystem.controller;

import com.lifesync.trustsystem.entity.Issue;
import com.lifesync.trustsystem.entity.TrustHistory;
import com.lifesync.trustsystem.entity.User;
import com.lifesync.trustsystem.enums.IssueStatus;
import com.lifesync.trustsystem.service.IssueService;
import com.lifesync.trustsystem.service.TrustService;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/issues")
public class IssueController {

    private final IssueService issueService;
    private final TrustService trustService;  // ✅ add this line

    // ✅ constructor updated to include TrustService
    public IssueController(IssueService issueService, TrustService trustService) {
        this.issueService = issueService;
        this.trustService = trustService;
    }

    @GetMapping("/new")
    public String newIssue(Model model) {
        model.addAttribute("issue", new Issue());
        return "create-issue";
    }
    @PostMapping
    public String createIssue(@ModelAttribute Issue issue) {

        issue.setStatus(IssueStatus.OPEN);

        // ✅ TEMPORARY: assign a test user so trust history works
        User testUser = trustService.getAnyUser(); // We'll create this method in TrustService
        issue.setReportedBy(testUser);
        issue.setAssignedTo(testUser); // optional, for testing

        issueService.save(issue);

        // 🔥 Log trust history
        TrustHistory history = new TrustHistory();
        history.setAction("ISSUE_CREATED");
        history.setReason("User created a new issue");
        history.setScoreChange(+2);
        history.setActionDate(LocalDate.now());
        history.setUser(issue.getReportedBy());

        trustService.log(history);

        return "redirect:/dashboard";
    }


    @GetMapping("/delete/{id}")
    public String deleteIssue(@PathVariable Long id) {
        issueService.delete(id);
        return "redirect:/dashboard";
    }
}

