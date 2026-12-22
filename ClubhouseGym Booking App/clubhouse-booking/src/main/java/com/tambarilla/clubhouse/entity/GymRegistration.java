package com.tambarilla.clubhouse.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "gym_registrations")
public class GymRegistration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    @ManyToOne
    @JoinColumn(name = "gym_slot_id")
    private GymSlot gymSlot;

    private String beneficiaryType; // 'SELF' or 'FAMILY'

    @ManyToOne
    @JoinColumn(name = "family_member_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private FamilyMember familyMember; // null if SELF

    private String monthYear; // e.g. '2026-10'
    private String status = "CONFIRMED";

    public GymRegistration() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public GymSlot getGymSlot() { return gymSlot; }
    public void setGymSlot(GymSlot gymSlot) { this.gymSlot = gymSlot; }

    public String getBeneficiaryType() { return beneficiaryType; }
    public void setBeneficiaryType(String beneficiaryType) { this.beneficiaryType = beneficiaryType; }

    public FamilyMember getFamilyMember() { return familyMember; }
    public void setFamilyMember(FamilyMember familyMember) { this.familyMember = familyMember; }

    public String getMonthYear() { return monthYear; }
    public void setMonthYear(String monthYear) { this.monthYear = monthYear; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
