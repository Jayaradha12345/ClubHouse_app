package com.tambarilla.clubhouse.controller;

import com.tambarilla.clubhouse.dto.FamilyMemberRequest;
import com.tambarilla.clubhouse.entity.FamilyMember;
import com.tambarilla.clubhouse.service.FamilyMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/family")
public class FamilyMemberController {

    @Autowired
    private FamilyMemberService familyService;

    // GET http://localhost:8080/api/family/list?userId=1
    @GetMapping("/list")
    public ResponseEntity<?> getFamilyMembers(@RequestParam Long userId) {
        try {
            List<FamilyMember> members = familyService.getFamilyMembers(userId);
            return ResponseEntity.ok(members);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // POST http://localhost:8080/api/family/add
    @PostMapping("/add")
    public ResponseEntity<?> addFamilyMember(@RequestBody FamilyMemberRequest request) {
        try {
            FamilyMember member = familyService.addFamilyMember(
                    request.getUserId(),
                    request.getFullName(),
                    request.getRelationship(),
                    request.getAge()
            );
            return ResponseEntity.ok(member);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // DELETE http://localhost:8080/api/family/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteFamilyMember(@PathVariable Long id) {
        try {
            familyService.deleteFamilyMember(id);
            return ResponseEntity.ok("Family member removed successfully.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
