package com.mentor_meet_app.MentorMeetingAppp.controller;

import com.mentor_meet_app.MentorMeetingAppp.model.Mentee;
import com.mentor_meet_app.MentorMeetingAppp.model.Role;
import com.mentor_meet_app.MentorMeetingAppp.model.User;
import com.mentor_meet_app.MentorMeetingAppp.repository.MenteeRepository;
import com.mentor_meet_app.MentorMeetingAppp.repository.UserRepository;
import com.mentor_meet_app.MentorMeetingAppp.security.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final MenteeRepository menteeRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    AuthController(UserRepository userRepository,MenteeRepository menteeRepository,JwtUtil jwtUtil,PasswordEncoder passwordEncoder){
        this.jwtUtil=jwtUtil;
        this.menteeRepository=menteeRepository;
        this.userRepository=userRepository;
        this.passwordEncoder=passwordEncoder;
    }
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if(userRepository.findByEmail(user.getEmail()).isPresent()){
            return new ResponseEntity<>("User Already Exists",HttpStatus.BAD_REQUEST);
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.MENTEE);
        user.setActive(true);

        User savedUser = userRepository.save(user);

        menteeRepository.save(
                Mentee.builder()
                        .userId(savedUser.getId())
                        .build()
        );



        return new ResponseEntity("Mentee registered successfully", HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User request){
       User user=userRepository.findByEmail(request.getEmail()).orElseThrow(()->new RuntimeException("User does not exists"));
       if(!passwordEncoder.matches(request.getPassword(),user.getPassword())){
           throw new RuntimeException("Invalid password");
       }
       return new ResponseEntity(jwtUtil.generateToken(user.getEmail(),user.getRole().name()), HttpStatus.OK);
    }
}
