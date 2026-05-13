package org.keycloak.test.logparser;

import java.util.List;
import java.util.stream.Collectors;

public class MarkdownReportGenerator implements ReportGenerator {

    public void printReport(List<GitHubRun> runs, List<TestFailure> failedTests) {
        Objects.requireNonNull(failedTests, "failedTests cannot be null");
        Objects.requireNonNull(runs, "runs cannot be null");
        printRunSummary(runs);
        printFailedTests(failedTests);
    }

    private void printRunSummary(List<GitHubRun> runs) {
        List<RunFailure> failedRuns = Utils.toRunFailures(runs);

        System.out.println
        System.out.println
        System.out.println

        for (RunFailure run : failedRuns) {
            String failures = run.details().stream()
                    .map(r -> "[" + r.runId() + "](" + r.url() + ")")
                    .collect(Collectors.joining(" "));
            System.out.println
        }
    }

    public void printFailedTests(List<TestFailure> failedTests) {
        System.out.println
        System.out.println
        System.out.println
        for (TestFailure failedTest : failedTests) {
            String failures = failedTest.details().stream()
                    .map(r -> "[" + r.runId() + "](" + r.url() + ")")
                    .collect(Collectors.joining(" "));
            System.out.println
        }
    }

}
