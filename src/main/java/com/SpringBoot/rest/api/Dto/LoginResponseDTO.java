package com.SpringBoot.rest.api.Dto;

import java.util.Set;

public class LoginResponseDTO {

    private String jwtToken;
    private String usernames;
    private Set<String> roles;

    private LoginResponseDTO(Builder builder) {
        this.jwtToken = builder.jwtToken;
        this.usernames = builder.usernames;
        this.roles = builder.roles;
    }

    // ✅ Add this static builder() method
    public static Builder builder() {
        return new Builder();
    }

    // ✅ Static inner Builder class
    public static class Builder {
        private String jwtToken;
        private String usernames;
        private Set<String> roles;

        public Builder jwtToken(String jwtToken) {
            this.jwtToken = jwtToken;
            return this;
        }

        public Builder usernames(String usernames) {
            this.usernames = usernames;
            return this;
        }

        public Builder roles(Set<String> roles) {
            this.roles = roles;
            return this;
        }

        public LoginResponseDTO build() {
            return new LoginResponseDTO(this);
        }
    }

    // Getters and Setters
    public String getUsernames() {
        return usernames;
    }

    public void setUsernames(String usernames) {
        this.usernames = usernames;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }

    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }
}
