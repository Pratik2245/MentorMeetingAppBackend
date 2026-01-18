package com.mentor_meet_app.MentorMeetingAppp.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "mentees")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Mentee {

    @Id
    private String id;

    private String userId;           // Reference to User
    private String mentorId;         // Assigned mentor

    private String education;        // BTech, MCA, etc
    private List<String> documents=new ArrayList<>();  // Resume, certificates URLs
}

