package org.example.service;

import org.example.model.LogEntry;
import org.example.enums.LogLevelEnum;

public class LoggingService {
    public <TReq, TRes> void log(LogLevelEnum level, String operation, String user, TReq request, TRes response, Throwable error) {
        LogEntry<TReq, TRes> entry = new LogEntry<>(level, operation, user, request, response, error);
        entry.printLog();
    }
}
