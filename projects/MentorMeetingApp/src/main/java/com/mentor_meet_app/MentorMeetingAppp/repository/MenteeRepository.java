package com.mentor_meet_app.MentorMeetingAppp.repository;

import com.mentor_meet_app.MentorMeetingAppp.model.Mentee;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface MenteeRepository extends MongoRepository<Mentee,String> {
    Optional<Mentee> findByUserId(String userId);

}
