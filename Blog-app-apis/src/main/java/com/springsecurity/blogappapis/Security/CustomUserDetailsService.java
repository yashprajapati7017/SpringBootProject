package com.springsecurity.blogappapis.Security;

import com.springsecurity.blogappapis.Entity.UserEntity;
import com.springsecurity.blogappapis.Repository.UserRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private UserRepo userRepo;

    public  CustomUserDetailsService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        UserEntity userEntity=userRepo.findByEmail(username).orElseThrow(
                ()->new UsernameNotFoundException(username));

        return new CustomUserDetails(userEntity);
    }
}
