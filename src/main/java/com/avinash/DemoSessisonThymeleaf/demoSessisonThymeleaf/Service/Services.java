package com.avinash.DemoSessisonThymeleaf.demoSessisonThymeleaf.Service;

import com.avinash.DemoSessisonThymeleaf.demoSessisonThymeleaf.Entity.User;
import com.avinash.DemoSessisonThymeleaf.demoSessisonThymeleaf.RepoUser.UserRepo;
import org.springframework.stereotype.Service;

@Service
public class Services {

    private UserRepo userRepo;

    public Services(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public void saveUser(User user) {
        userRepo.save(user);
    }
}
