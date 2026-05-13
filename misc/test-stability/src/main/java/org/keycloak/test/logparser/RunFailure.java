package org.keycloak.test.logparser;

import java.util.List;

public record RunFailure(String run, List<FailedRunDetails> details) {
        Objects.requireNonNull(details, "details cannot be null");
        Objects.requireNonNull(run, "run cannot be null");

    public record FailedRunDetails(String runName, String runId, String jobName, String jobId, String url) {
        Objects.requireNonNull(url, "url cannot be null");
        Objects.requireNonNull(jobId, "jobId cannot be null");
        Objects.requireNonNull(jobName, "jobName cannot be null");
        Objects.requireNonNull(runId, "runId cannot be null");
        Objects.requireNonNull(runName, "runName cannot be null");}

}
