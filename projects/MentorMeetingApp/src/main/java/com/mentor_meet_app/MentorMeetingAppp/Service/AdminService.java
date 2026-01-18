package com.mentor_meet_app.MentorMeetingAppp.Service;

import com.mentor_meet_app.MentorMeetingAppp.DTO.CreateMenteeRequest;
import com.mentor_meet_app.MentorMeetingAppp.DTO.CreateMentorRequest;
import com.mentor_meet_app.MentorMeetingAppp.model.Mentee;
import com.mentor_meet_app.MentorMeetingAppp.model.Mentor;
import com.mentor_meet_app.MentorMeetingAppp.model.Role;
import com.mentor_meet_app.MentorMeetingAppp.model.User;
import com.mentor_meet_app.MentorMeetingAppp.repository.MenteeRepository;
import com.mentor_meet_app.MentorMeetingAppp.repository.MentorRepository;
import com.mentor_meet_app.MentorMeetingAppp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {
    private final UserRepository userRepo;
    private final MentorRepository mentorRepo;
    private final MenteeRepository menteeRepo;
    private final PasswordEncoder passwordEncoder;

    public void createMentor(CreateMentorRequest req) {
        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(Role.MENTOR);
        user.setActive(true);

        userRepo.save(user);

        Mentor mentor = new Mentor();
        mentor.setUserId(user.getId());
        mentor.setExpertise(Collections.singletonList(req.getExpertise()));

        mentorRepo.save(mentor);
    }

    public void createMentee(CreateMenteeRequest req) {
        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(Role.MENTEE);
        user.setActive(true);

        userRepo.save(user);

        Mentee mentee = new Mentee();
        mentee.setUserId(user.getId());

        menteeRepo.save(mentee);
    }

    public void blockUser(String userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setActive(false);
        userRepo.save(user);
    }

    public void unblockUser(String userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setActive(true);
        userRepo.save(user);
    }

    public void assignMentor(String mentorId, String menteeId) {
        Mentor mentor = mentorRepo.findById(mentorId)
                .orElseThrow(() -> new RuntimeException("Mentor not found"));

        Mentee mentee = menteeRepo.findById(menteeId)
                .orElseThrow(() -> new RuntimeException("Mentee not found"));

        mentor.getMenteeIds().add(menteeId);
        mentee.setMentorId(mentorId);

        mentorRepo.save(mentor);
        menteeRepo.save(mentee);
    }

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }
}
