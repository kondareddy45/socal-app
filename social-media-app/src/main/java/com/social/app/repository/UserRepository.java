package com.social.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.social.app.model.User;

public interface UserRepository extends JpaRepository<User,Long> {

}
