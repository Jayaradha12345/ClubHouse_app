package com.tambarilla.clubhouse.dto;

public class GymRegistrationRequest {
    private Long userId;
    private Long gymSlotId;
    private String beneficiaryType; // 'SELF' or 'FAMILY'
    private Long familyMemberId;    // null if SELF
    private String monthYear;        // e.g. '2026-10'

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getGymSlotId() { return gymSlotId; }
    public void setGymSlotId(Long gymSlotId) { this.gymSlotId = gymSlotId; }

    public String getBeneficiaryType() { return beneficiaryType; }
    public void setBeneficiaryType(String beneficiaryType) { this.beneficiaryType = beneficiaryType; }

    public Long getFamilyMemberId() { return familyMemberId; }
    public void setFamilyMemberId(Long familyMemberId) { this.familyMemberId = familyMemberId; }

    public String getMonthYear() { return monthYear; }
    public void setMonthYear(String monthYear) { this.monthYear = monthYear; }
}
