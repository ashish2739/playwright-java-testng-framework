package com.automation.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/** One row of login test data (maps 1:1 to an object in login.json). */
@JsonIgnoreProperties(ignoreUnknown = true)
public class LoginData {

    private String description;
    private String username;
    private String password;
    private boolean expectedSuccess;
    private String expectedError;

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public boolean isExpectedSuccess() { return expectedSuccess; }
    public void setExpectedSuccess(boolean expectedSuccess) { this.expectedSuccess = expectedSuccess; }

    public String getExpectedError() { return expectedError; }
    public void setExpectedError(String expectedError) { this.expectedError = expectedError; }

    @Override
    public String toString() {
        return description;   // shows up as the readable name in reports
    }
}
