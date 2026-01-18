package com.mentor_meet_app.MentorMeetingAppp.DTO;

import lombok.Data;

@Data
public class CreateMentorRequest {
    private String name;
    private String email;
    private String password;
    private String expertise;
}

