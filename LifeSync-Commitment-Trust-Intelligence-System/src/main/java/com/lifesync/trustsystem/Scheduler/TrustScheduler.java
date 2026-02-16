package com.lifesync.trustsystem.Scheduler;

import java.time.LocalDate;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.lifesync.trustsystem.Repository.TrustHistoryRepository;
import com.lifesync.trustsystem.entity.Issue;
import com.lifesync.trustsystem.entity.TrustHistory;
import com.lifesync.trustsystem.enums.IssueStatus;
import com.lifesync.trustsystem.service.IssueService;
import com.lifesync.trustsystem.service.UserService;

@Component
public class TrustScheduler {

    private final IssueService issueService;
    private final TrustHistoryRepository historyRepo;
    private final UserService userService;

    public TrustScheduler(IssueService issueService,
                          TrustHistoryRepository historyRepo,
                          UserService userService) {
        this.issueService = issueService;
        this.historyRepo = historyRepo;
        this.userService = userService;
    }

    @Scheduled(cron = "0 */1 * * * ?")
    public void runAutoDelayCheck() {

        List<Issue> issues = issueService.findAll();

        for (Issue issue : issues) {

            if (issue.getDeadline() != null &&
                issue.getDeadline().isBefore(LocalDate.now()) &&
                issue.getStatus() == IssueStatus.OPEN &&
                issue.getAssignedTo() != null) {

                issue.setStatus(IssueStatus.DELAYED);
                issueService.save(issue);

                TrustHistory history = new TrustHistory();
                history.setAction("ISSUE_OVERDUE");
                history.setReason("Issue not resolved before deadline");
                history.setScoreChange(-5);
                history.setActionDate(LocalDate.now());
                history.setUser(issue.getAssignedTo());

                historyRepo.save(history);

                issue.getAssignedTo().setTrustScore(
                        issue.getAssignedTo().getTrustScore() - 5
                );

                userService.save(issue.getAssignedTo());
            }
        }
    }
}
