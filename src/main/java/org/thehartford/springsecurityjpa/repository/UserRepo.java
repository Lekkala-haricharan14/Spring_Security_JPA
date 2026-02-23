package org.thehartford.springsecurityjpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.thehartford.springsecurityjpa.model.MyUser;

import java.util.Optional;


@Repository
public interface UserRepo extends JpaRepository<MyUser,Long> {
    Optional<MyUser> findByUsername(String username);
}
