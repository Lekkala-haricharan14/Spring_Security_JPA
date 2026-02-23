package org.thehartford.springsecurityjpa.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.thehartford.springsecurityjpa.model.MyUser;
import org.thehartford.springsecurityjpa.repository.UserRepo;

@Service
public class MyUserService implements UserDetailsService {
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        MyUser mu = userRepo.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Invalid username"));

        return User.withUsername(mu.getUsername())
                .password(mu.getPassword())
                .roles(mu.getRole())
                .build();
    }

    public MyUser registerUser(MyUser user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepo.save(user);
    }
}
