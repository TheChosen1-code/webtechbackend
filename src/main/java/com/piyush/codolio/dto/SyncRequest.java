package com.piyush.codolio.dto;

public class SyncRequest {
    private String platform;
    private String handle;

    public SyncRequest() {}

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getHandle() {
        return handle;
    }

    public void setHandle(String handle) {
        this.handle = handle;
    }
}
