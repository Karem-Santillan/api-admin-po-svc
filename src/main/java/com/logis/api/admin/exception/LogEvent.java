package com.logis.api.admin.exception;

public class LogEvent {
    private LogData log_data;

    public LogEvent(LogData logData) {
        this.log_data = logData;
    }

    public LogData getLog_data() { return log_data; }
    public void setLog_data(LogData log_data) { this.log_data = log_data; }
}
