package com.hkt.erp_pos.security;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.hkt.erp_pos.model.User;


public class CustomUserDetails implements UserDetails {

    private final User user;

    public CustomUserDetails(User user) {
        this.user = user;
    }

    // Trả về Entity User gốc
    public User getUser() {
        return user;
    }

    // Username dùng để đăng nhập
    @Override
    public String getUsername() {
        return user.getUsername();
    }

    // Password đã mã hóa BCrypt
    @Override
    public String getPassword() {
        return user.getPassword();
    }

    // Quyền của user
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return List.of(
                new SimpleGrantedAuthority(
                        "ROLE_" + user.getRole().name())
        );
    }

    // Các trạng thái tài khoản
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}