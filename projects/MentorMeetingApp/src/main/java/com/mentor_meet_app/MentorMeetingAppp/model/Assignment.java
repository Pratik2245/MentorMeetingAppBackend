package com.mentor_meet_app.MentorMeetingAppp.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "assignments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Assignment {

    @Id
    private String id;

    private String mentorId;
    private String menteeId;

    private String title;
    private String description;
    private String submissionUrl;   // GitHub / Drive / PDF

    private AssignmentStatus status;

    private String feedback;

    @CreatedDate
    private LocalDateTime createdAt;
}

