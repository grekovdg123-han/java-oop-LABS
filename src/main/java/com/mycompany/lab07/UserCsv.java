package com.mycompany.lab07;

import java.time.LocalDate;

public record UserCsv(long id, String username, String email, String password,
                      String role, LocalDate createdAt) {
    @Override
    public String toString() {
        return "#" + id + " " + username + " (" + email + "), роль: " + role;
    }
}
