package com.mycompany.lab06;

public class User {
    private long id;
    private String username;
    private String email;
    private String password;
    private String role;

    public User(String username, String email, String password, String role) {
        setUsername(username);
        setEmail(email);
        setPassword(password);
        setRole(role);
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getRole() { return role; }

    public void setUsername(String username) {
        if (username == null || username.isBlank())
            throw new InvalidUserDataException("username не может быть пустым");
        this.username = username;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@"))
            throw new InvalidUserDataException("email должен содержать @");
        this.email = email;
    }

    public void setPassword(String password) {
        if (password == null || password.length() < 8)
            throw new InvalidUserDataException("password должен содержать не менее 8 символов");
        this.password = password;
    }

    public void setRole(String role) {
        if (role == null || role.isBlank())
            throw new InvalidUserDataException("role не может быть пустой");
        this.role = role;
    }

    @Override
    public String toString() {
        return "Пользователь #" + id + ": " + username + ", " + email + ", роль " + role;
    }
}
