package com.mentor_meet_app.MentorMeetingAppp.controller;

import com.mentor_meet_app.MentorMeetingAppp.DTO.AssignMentorRequest;
import com.mentor_meet_app.MentorMeetingAppp.DTO.CreateMenteeRequest;
import com.mentor_meet_app.MentorMeetingAppp.DTO.CreateMentorRequest;
import com.mentor_meet_app.MentorMeetingAppp.Service.AdminService;
import com.mentor_meet_app.MentorMeetingAppp.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    private final AdminService adminService;
    @PostMapping("/mentor")
    public ResponseEntity<?> createMentor(@RequestBody CreateMentorRequest req) {
        adminService.createMentor(req);
        return ResponseEntity.ok("Mentor created");
    }

    @PostMapping("/mentee")
    public ResponseEntity<?> createMentee(@RequestBody CreateMenteeRequest req) {
        adminService.createMentee(req);
        return ResponseEntity.ok("Mentee created");
    }

    @PutMapping("/block/{userId}")
    public ResponseEntity<?> blockUser(@PathVariable String userId) {
        adminService.blockUser(userId);
        return ResponseEntity.ok("User blocked");
    }

    @PutMapping("/unblock/{userId}")
    public ResponseEntity<?> unblockUser(@PathVariable String userId) {
        adminService.unblockUser(userId);
        return ResponseEntity.ok("User unblocked");
    }

    @PostMapping("/assign")
    public ResponseEntity<?> assignMentor(@RequestBody AssignMentorRequest req) {
        adminService.assignMentor(req.getMentorId(), req.getMenteeId());
        return ResponseEntity.ok("Mentor assigned");
    }
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }
}
