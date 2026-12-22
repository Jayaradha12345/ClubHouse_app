package com.tambarilla.clubhouse.dto;

public class GymSubscriptionRequest {
    private Long userId;
    private String startMonthYear; // e.g. "2026-09" (optional, can default to current/start month)
    private String endMonthYear;   // e.g. "2026-12"

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getStartMonthYear() { return startMonthYear; }
    public void setStartMonthYear(String startMonthYear) { this.startMonthYear = startMonthYear; }

    public String getEndMonthYear() { return endMonthYear; }
    public void setEndMonthYear(String endMonthYear) { this.endMonthYear = endMonthYear; }
}
