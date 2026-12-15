package com.techforge.academy.util;

import java.util.ArrayList;
import java.util.List;

/** Shared validation rules used by both registration (insert) and update. */
public final class StudentValidator {

    public static final int MIN_AGE = 16;
    public static final int MAX_AGE = 100;

    private StudentValidator() {
    }

    /** Returns a list of error messages. An empty list means everything is valid. */
    public static List<String> validate(String fullName, String email, String ageText, String course) {
        List<String> errors = new ArrayList<>();

        if (fullName.isEmpty()) {
            errors.add("Full name is required.");
        } else if (fullName.length() > 120) {
            errors.add("Full name must be 120 characters or less.");
        }

        if (email.isEmpty()) {
            errors.add("Email is required.");
        } else if (!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            errors.add("Please enter a valid email address.");
        } else if (email.length() > 150) {
            errors.add("Email must be 150 characters or less.");
        }

        if (course.isEmpty()) {
            errors.add("Course is required.");
        } else if (course.length() > 120) {
            errors.add("Course must be 120 characters or less.");
        }

        if (ageText.isEmpty()) {
            errors.add("Age is required.");
        } else {
            try {
                int age = Integer.parseInt(ageText);
                if (age < MIN_AGE || age > MAX_AGE) {
                    errors.add("Age must be between " + MIN_AGE + " and " + MAX_AGE + ".");
                }
            } catch (NumberFormatException e) {
                errors.add("Age must be a whole number.");
            }
        }
        return errors;
    }

    /** MySQL error 1062 / SQLState 23000 = duplicate value in a UNIQUE column (email). */
    public static boolean isDuplicate(java.sql.SQLException e) {
        return e.getErrorCode() == 1062 || "23000".equals(e.getSQLState());
    }
}
