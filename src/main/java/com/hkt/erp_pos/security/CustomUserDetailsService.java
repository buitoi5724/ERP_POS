package com.hkt.erp_pos.security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.hkt.erp_pos.repository.UserRepository;
import com.hkt.erp_pos.model.User;


@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Optional<User> optionalUser =
                repository.findByUsername(username);

        if (optionalUser.isEmpty()) {
            throw new UsernameNotFoundException(
                    "Không tìm thấy user " + username);
        }

        User user = optionalUser.get();

        return new CustomUserDetails(user);
    }

}