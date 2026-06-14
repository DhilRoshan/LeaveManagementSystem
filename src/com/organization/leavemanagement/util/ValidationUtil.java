package com.organization.leavemanagement.util;

public class ValidationUtil {

    public static boolean isValidString(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static boolean isValidDays(int days) {
        return days > 0;
    }

}