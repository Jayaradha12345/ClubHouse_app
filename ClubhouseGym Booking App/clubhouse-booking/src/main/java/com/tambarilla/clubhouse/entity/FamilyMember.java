package com.tambarilla.clubhouse.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "family_members")
public class FamilyMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Generate the ID automatically when a new FamilyMember is saved.
    private Long id;

    @ManyToOne // Many FamilyMember records can belong to one User.
    @JoinColumn(name = "user_id") // creates the relationship between the two tables.
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    private String fullName;
    private String relationship;
    private Integer age;

    public FamilyMember() {}

    public FamilyMember(User user, String fullName, String relationship, Integer age) {
        this.user = user;
        this.fullName = fullName;
        this.relationship = relationship;
        this.age = age;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getRelationship() { return relationship; }
    public void setRelationship(String relationship) { this.relationship = relationship; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
}
