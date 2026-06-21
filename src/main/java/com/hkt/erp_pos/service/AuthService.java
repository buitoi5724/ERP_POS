package com.hkt.erp_pos.service;

import com.hkt.erp_pos.enums.Role;
import com.hkt.erp_pos.model.User;
import com.hkt.erp_pos.repository.UserRepository;

public class AuthService {

    private final UserRepository repository = new UserRepository();

    public User login(String username, String password) {

        if (username == null || password == null) {
            return null;
        }
        username = username.trim();
        password = password.trim();

        if (username.isEmpty() || password.isEmpty()) {
            return null;
        }
        return repository.login(username, password);
    }
    // =========================
    // REGISTER
    // =========================
    public boolean register(String username, String password, Role role) {

        if (username == null || password == null || role == null) {
            return false;
        }
        username = username.trim();

        if (username.isEmpty() || password.isEmpty()) {
            return false;
        }

        if (repository.findByUsername(username) != null) {
            return false; // đã tồn tại user
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(role);
        return repository.save(user);
    }

    public boolean hasRole(User user, Role role) {
        return user != null && user.getRole() == role;
    }
    public boolean isAdmin(User user) {
        return hasRole(user, Role.ADMIN);
    }
    private final UserRepository userRepository = new UserRepository();
    public boolean forgotPassword (String username , String newPassword ) {
    	
    	User user = userRepository.findByUsername(username);
    	
    	if( user == null ) {
    		return false ;
    	}
    	return userRepository.changePassword(username, newPassword);
    }
    
    
    
    
}