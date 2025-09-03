package org.example.model;

import org.example.enums.LogLevelEnum;

import java.time.LocalDateTime;

public class LogEntry<TReq, TRes> {
    private LocalDateTime timestamp;
    private LogLevelEnum level;
    private String operation;
    private String user;
    private TReq request;
    private TRes response;
    private Throwable error;

    public LogEntry(LogLevelEnum level, String operation, String user, TReq request, TRes response, Throwable error) {
        this.timestamp = LocalDateTime.now();
        this.level = level;
        this.operation = operation;
        this.user = user;
        this.request = request;
        this.response = response;
        this.error = error;
    }

    public void printLog() {
        System.out.println("[TIMESTAMP] " + timestamp);
        System.out.println("[LEVEL]     " + level);
        System.out.println("[OPERATION] " + operation);
        System.out.println("[USER]      " + user);

        if (request != null) {
            System.out.println("[TYPE]      " + request.getClass().getName());
            System.out.println("[REQUEST]   " + request);
        }
        if (response != null) {
            System.out.println("[RESPONSE]  " + response);
        }
        if (error != null) {
            System.out.println("[ERROR]     " + error);
            System.out.println("[STACKTRACE]");
            for (StackTraceElement el : error.getStackTrace()) {
                System.out.println("    at " + el);
            }
        }
        System.out.println("-----------------------------------------------------");
    }
}
