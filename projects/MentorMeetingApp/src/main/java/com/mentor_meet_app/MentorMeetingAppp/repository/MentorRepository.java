package com.mentor_meet_app.MentorMeetingAppp.repository;

import com.mentor_meet_app.MentorMeetingAppp.model.Mentor;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface MentorRepository extends MongoRepository<Mentor,String> {
    Optional<Mentor> findByUserId(String userId);

}
