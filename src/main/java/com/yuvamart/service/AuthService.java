
package com.yuvamart.service;

import com.yuvamart.dao.UserDAO;
import com.yuvamart.model.User;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.SQLException;
import java.util.Locale;

public class AuthService {

    private final UserDAO userDAO;

    public AuthService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    public boolean register(String name, String email,
                            String password, String role)
            throws SQLException {

        if (name == null || name.isBlank()
                || email == null || password == null
                || password.length() < 8) {
            return false;
        }

        String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);
        String normalizedRole = role == null
                ? "" : role.trim().toUpperCase(Locale.ROOT);

        if (!normalizedRole.equals("BUYER")
                && !normalizedRole.equals("SELLER")) {
            return false;
        }

        if (userDAO.findByEmail(normalizedEmail) != null) {
            return false;
        }

        String passwordHash = BCrypt.hashpw(
                password, BCrypt.gensalt(12));

        User user = new User(
                0,
                name.trim(),
                normalizedEmail,
                passwordHash,
                normalizedRole
        );

        return userDAO.createUser(user);
    }

    public User login(String email, String password)
            throws SQLException {

        if (email == null || password == null) {
            return null;
        }

        String normalizedEmail =
                email.trim().toLowerCase(Locale.ROOT);

        User user = userDAO.findByEmail(normalizedEmail);

        if (user == null) {
            return null;
        }

        boolean validPassword = BCrypt.checkpw(
                password, user.getPasswordHash());

        return validPassword ? user : null;
    }
}
