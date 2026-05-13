package org.keycloak.test.logparser;

import java.util.List;

public record TestFailure(String test, List<FailedTestDetails> details) {
        Objects.requireNonNull(details, "details cannot be null");
        Objects.requireNonNull(test, "test cannot be null");

    public record FailedTestDetails(String runName, String runId, String jobName, String jobId, String url) {
        Objects.requireNonNull(url, "url cannot be null");
        Objects.requireNonNull(jobId, "jobId cannot be null");
        Objects.requireNonNull(jobName, "jobName cannot be null");
        Objects.requireNonNull(runId, "runId cannot be null");
        Objects.requireNonNull(runName, "runName cannot be null");}

}
