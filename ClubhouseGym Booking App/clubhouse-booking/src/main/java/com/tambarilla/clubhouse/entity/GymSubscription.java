package com.tambarilla.clubhouse.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import java.time.LocalDateTime;

@Entity
@Table(name = "gym_subscriptions")
public class GymSubscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    private String startMonthYear; // e.g. '2026-09'
    private String endMonthYear;   // e.g. '2026-12'
    private String status = "ACTIVE"; // 'ACTIVE', 'EXPIRED', 'CANCELLED'
    private LocalDateTime renewedAt = LocalDateTime.now();

    public GymSubscription() {}

    public GymSubscription(User user, String startMonthYear, String endMonthYear, String status) {
        this.user = user;
        this.startMonthYear = startMonthYear;
        this.endMonthYear = endMonthYear;
        this.status = status;
        this.renewedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getStartMonthYear() { return startMonthYear; }
    public void setStartMonthYear(String startMonthYear) { this.startMonthYear = startMonthYear; }

    public String getEndMonthYear() { return endMonthYear; }
    public void setEndMonthYear(String endMonthYear) { this.endMonthYear = endMonthYear; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getRenewedAt() { return renewedAt; }
    public void setRenewedAt(LocalDateTime renewedAt) { this.renewedAt = renewedAt; }
}
