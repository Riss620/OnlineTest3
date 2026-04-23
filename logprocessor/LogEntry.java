package org.example.logprocessor;

public class LogEntry {
    private final String timestamp ;
    private final String userId;
    private final String action;

    public LogEntry(String timestamp,String userId,String action){
        this.timestamp = timestamp;
        this.userId = userId;
        this.action = action;
    }
    public String getUserId(){
        return userId;
    }
}
