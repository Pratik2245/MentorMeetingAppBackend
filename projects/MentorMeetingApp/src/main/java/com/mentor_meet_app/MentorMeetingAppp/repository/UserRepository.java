package com.mentor_meet_app.MentorMeetingAppp.repository;


import com.mentor_meet_app.MentorMeetingAppp.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {

    Optional<User> findByEmail(String email);
}
