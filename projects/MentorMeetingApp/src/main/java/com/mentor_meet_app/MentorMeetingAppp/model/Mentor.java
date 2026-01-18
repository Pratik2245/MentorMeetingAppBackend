package com.mentor_meet_app.MentorMeetingAppp.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "mentors")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Mentor {

    @Id
    private String id;

    private String userId;              // Reference to User
    private List<String> expertise=new ArrayList<>();     // ["Spring", "DSA"]

    private List<String> menteeIds=new ArrayList<>();     // Assigned mentees
}

