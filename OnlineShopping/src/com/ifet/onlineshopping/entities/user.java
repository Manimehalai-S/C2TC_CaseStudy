package com.ifet.onlineshopping.entities;

public class user {
	protected int userId;
    protected String username;
    protected String email;

    public user(int userId, String username, String email) {
        this.userId = userId;
        this.username = username;
        this.email = email;
    }

    public int getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }

    public String getRole() {
		return null;
	}

}
