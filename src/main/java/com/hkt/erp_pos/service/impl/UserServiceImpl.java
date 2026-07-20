package com.hkt.erp_pos.service.impl;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hkt.erp_pos.enums.Role;
import com.hkt.erp_pos.model.User;
import com.hkt.erp_pos.repository.UserRepository;
import com.hkt.erp_pos.service.UserService;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    public UserServiceImpl(UserRepository repository ,  PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<User> findAll() {

        List<User> users = repository.findAll();

        System.out.println("Users: " + users.size());

        return users;
    }
    @Override
    public User findById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found."));
    }

    @Override
    public User addUser(User user) {

        validateUser(user);

        if (repository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username already exists.");
        }

        return repository.save(user);
    }

    @Override
    public User updateUser(User user) {

        User old = findById(user.getId());

        validateUser(user);

        if (!old.getUsername().equals(user.getUsername())
                && repository.existsByUsername(user.getUsername())) {

            throw new RuntimeException("Username already exists.");
        }

        return repository.save(user);
    }

    @Override
    public void deleteUser(Integer id) {

        User user = findById(id);

        repository.delete(user);
    }

    @Override
    public List<User> search(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return repository.findAll();
        }

        return repository.findAll().stream()
                .filter(u -> u.getUsername()
                        .toLowerCase()
                        .contains(keyword.trim().toLowerCase()))
                .toList();
    }
    @Override
    public List<User> filterByRole(Role role) {

        if (role == null) {
            return repository.findAll();
        }

        return repository.findAll().stream()
                .filter(user -> user.getRole() == role)
                .toList();
    }
    @Override
    public void resetPassword(Integer id) {

        System.out.println("Reset password for user id = " + id);

        User user = findById(id);

        user.setPassword(passwordEncoder.encode("123456"));

        repository.save(user);

        System.out.println("Password reset completed.");
    }
    /**
     * Validate User
     */
    private void validateUser(User user) {

        if (user == null) {
            throw new RuntimeException("User is null.");
        }

        if (user.getUsername() == null || user.getUsername().isBlank()) {
            throw new RuntimeException("Username is required.");
        }

        if (user.getPassword() == null || user.getPassword().isBlank()) {
            throw new RuntimeException("Password is required.");
        }

        if (user.getRole() == null) {
            throw new RuntimeException("Role is required.");
        }
    }
}