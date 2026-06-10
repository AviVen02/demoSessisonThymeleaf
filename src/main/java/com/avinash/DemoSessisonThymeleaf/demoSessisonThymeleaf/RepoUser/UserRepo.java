package com.avinash.DemoSessisonThymeleaf.demoSessisonThymeleaf.RepoUser;

import com.avinash.DemoSessisonThymeleaf.demoSessisonThymeleaf.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {


    Optional<User> findByEmail(String email);
}
