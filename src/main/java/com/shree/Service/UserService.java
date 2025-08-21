package com.shree.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.shree.Repo.UserRepository;
import com.shree.entity.User;

@Service
public class UserService {
    @Autowired private UserRepository usrrepo;
    @Autowired private AuthenticationManager authmanager;
    @Autowired private BCryptPasswordEncoder bycrpt;
    @Autowired public JwtService  jwtser;

    public User register(User user) {
        user.setPassword(bycrpt.encode(user.getPassword()));
        return usrrepo.save(user);
    }

    public String verify(User user) {
        try {
            Authentication auth = authmanager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
            return auth.isAuthenticated() ? jwtser.generateToken(user.getUsername()) :"OPPs" ;
        } catch (Exception e) {
            return e.getLocalizedMessage();
        }
    }
}