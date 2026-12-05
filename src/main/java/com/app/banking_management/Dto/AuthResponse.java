
package com.app.banking_management.Dto;

public class AuthResponse {

    private String token;
    private String tokenType;
    private String message;
    private String role;

    public AuthResponse() {
    }

    public AuthResponse(String token, String tokenType, String message, String role) {
        this.token = token;
        this.tokenType = tokenType;
        this.message = message;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public String getTokenType() {
        return tokenType;
    }

    public String getMessage() {
        return message;
    }

    public String getRole() {
        return role;
    }
}
