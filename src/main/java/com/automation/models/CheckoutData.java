package com.automation.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CheckoutData {

    private String description;
    private String firstName;
    private String lastName;
    private String postalCode;
    private boolean expectedSuccess;
    private String expectedError;

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
    public boolean isExpectedSuccess() { return expectedSuccess; }
    public void setExpectedSuccess(boolean expectedSuccess) { this.expectedSuccess = expectedSuccess; }
    public String getExpectedError() { return expectedError; }
    public void setExpectedError(String expectedError) { this.expectedError = expectedError; }

    @Override
    public String toString() { return description; }
}
