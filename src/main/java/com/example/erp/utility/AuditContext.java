package com.example.erp.utility;

public final class AuditContext {

    private static final ThreadLocal<String> currentUser = new ThreadLocal<>();

    private AuditContext() {}

    public static void setCurrentUser(String username) {
        currentUser.set(username);
    }

    public static String getCurrentUser() {
        return currentUser.get() != null ? currentUser.get() : "SYSTEM";
    }

    public static void clear() {
        currentUser.remove();
    }
}
