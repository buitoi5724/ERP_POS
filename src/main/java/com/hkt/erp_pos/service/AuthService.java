package com.hkt.erp_pos.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hkt.erp_pos.enums.Role;
import com.hkt.erp_pos.model.User;
import com.hkt.erp_pos.repository.UserRepository;
import com.hkt.erp_pos.security.CustomUserDetails;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Đăng ký
public boolean register (String username , String password ,Role role   ) {
	if (userRepository.existsByUsername(username)) {
		
	}
	User uesr = new User();
uesr.setUsername(username);
uesr.setPassword(passwordEncoder.encode(password));
uesr.setRole(role);

userRepository.save(uesr);
return true ;
	
}
    // Đăng nhập
    public User login(String username, String password) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                username,
                                password));

        SecurityContextHolder.getContext()
                .setAuthentication(authentication);

        CustomUserDetails userDetails =
                (CustomUserDetails) authentication.getPrincipal();

        return userDetails.getUser();
    }

    // Đăng xuất
    public void logout() {
        SecurityContextHolder.clearContext();
    }

    // Lấy user đang đăng nhập
    public User getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null
                || !authentication.isAuthenticated()
                || authentication.getPrincipal().equals("anonymousUser")) {
            return null;
        }

        CustomUserDetails userDetails =
                (CustomUserDetails) authentication.getPrincipal();

        return userDetails.getUser();
    }
    public boolean forgotPassword(String username, String newPassword) {

        Optional<User> optionalUser = userRepository.findByUsername(username);

        if (optionalUser.isEmpty()) {
            return false;
        }

        User user = optionalUser.get();

        user.setPassword(passwordEncoder.encode(newPassword));

        userRepository.save(user);

        return true;
    }
}