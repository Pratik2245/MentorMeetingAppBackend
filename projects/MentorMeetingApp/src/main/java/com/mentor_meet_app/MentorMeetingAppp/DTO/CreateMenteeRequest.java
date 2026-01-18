package com.mentor_meet_app.MentorMeetingAppp.DTO;

import lombok.Data;

@Data
public class CreateMenteeRequest {
    private String name;
    private String email;
    private String password;
}
