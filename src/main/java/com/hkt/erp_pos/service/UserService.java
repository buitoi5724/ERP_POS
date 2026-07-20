package com.hkt.erp_pos.service;
import com.hkt.erp_pos.enums.Role;
import java.util.List;

import com.hkt.erp_pos.model.User;

public interface UserService {

    /**
     * Lấy tất cả user
     */
    List<User> findAll();

    /**
     * Tìm user theo id
     */
    User findById(Integer id);

    /**
     * Thêm user
     */
    User addUser(User user);

    /**
     * Cập nhật user
     */
    User updateUser(User user);

    /**
     * Xóa user
     */
    void deleteUser(Integer id);

    /**
     * Tìm theo username
     */
    List<User> search(String keyword);
    /**
     * Lọc theo Role
     */
    List<User> filterByRole(Role role);
    /**
     * Reset mật khẩu về mặc định
     */
    void resetPassword(Integer id);
}