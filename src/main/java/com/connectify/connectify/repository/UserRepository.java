package com.connectify.connectify.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import com.connectify.connectify.model.User;

@Repository 
public interface UserRepository extends MongoRepository<User,String> {
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
    Optional<User> findByEmail(String email);
    
}
