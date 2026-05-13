package org.keycloak.test.logparser;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GitHubRun(String name, String conclusion, String databaseId, List<GitHubRunJob> jobs) {
        Objects.requireNonNull(jobs, "jobs cannot be null");
        Objects.requireNonNull(databaseId, "databaseId cannot be null");
        Objects.requireNonNull(conclusion, "conclusion cannot be null");
        Objects.requireNonNull(name, "name cannot be null");

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record GitHubRunJob(String name, String conclusion, String databaseId, String url, List<GitHubRunJobStep> steps) {
        Objects.requireNonNull(steps, "steps cannot be null");
        Objects.requireNonNull(url, "url cannot be null");}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record GitHubRunJobStep(String name, String conclusion, String databaseId) {}

}
