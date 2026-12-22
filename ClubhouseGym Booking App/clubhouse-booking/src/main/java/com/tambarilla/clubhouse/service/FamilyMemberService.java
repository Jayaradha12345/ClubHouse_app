package com.tambarilla.clubhouse.service;

import com.tambarilla.clubhouse.entity.FamilyMember;
import com.tambarilla.clubhouse.entity.User;
import com.tambarilla.clubhouse.repository.FamilyMemberRepository;
import com.tambarilla.clubhouse.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FamilyMemberService {

    @Autowired
    private FamilyMemberRepository familyMemberRepo;

    @Autowired
    private UserRepository userRepo;

    // 1. Get all family members under a villa
    public List<FamilyMember> getFamilyMembers(Long userId) {
        return familyMemberRepo.findByUserId(userId);
    }

    // 2. Add family member
    public FamilyMember addFamilyMember(Long userId, String fullName, String relationship, Integer age) {
        Optional<User> optionalUser = userRepo.findById(userId);

        if (!optionalUser.isPresent()) {
            throw new RuntimeException("User not found with ID: " + userId);
        }

        User user = optionalUser.get();
        FamilyMember member = new FamilyMember(user, fullName, relationship, age);
        return familyMemberRepo.save(member);
    }

    // 3. Delete family member
    public void deleteFamilyMember(Long memberId) {
        familyMemberRepo.deleteById(memberId);
    }
}
