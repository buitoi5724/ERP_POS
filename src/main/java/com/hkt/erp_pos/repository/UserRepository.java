package com.hkt.erp_pos.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.hkt.erp_pos.common.DatabaseConnection;
import com.hkt.erp_pos.enums.Role;
import com.hkt.erp_pos.model.User;

public class UserRepository {
 
public User login (String username , String password ) {
	String sql = " select * from users where username = ? and password = ? ";
	try (Connection conn = new DatabaseConnection().getConnection();
			PreparedStatement ps = conn.prepareStatement(sql)){
		ps.setString(1, username);
		ps.setString(2, password);
		try(ResultSet rs = ps.executeQuery()){
			if(rs.next()) {
				return createUser(rs);
			}
		}
	}catch (Exception e) {
		e.printStackTrace();
	}
	return null ;
}
	public User findByUsername(String username) {
		String sql = "SELECT * FROM users WHERE username = ?";
		try (Connection conn = new DatabaseConnection().getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, username);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return createUser(rs);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public boolean save(User user) {
		String sql = "INSERT INTO users(username, password, role) VALUES (?, ?, ?)";
		try (Connection conn = new DatabaseConnection().getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, user.getUsername());
			ps.setString(2, user.getPassword());
			ps.setString(3, user.getRole().name());

			return ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}
	private User createUser(ResultSet rs) throws Exception {

		User user = new User();

		user.setId(rs.getInt("id"));
		user.setUsername(rs.getString("username"));
		user.setPassword(rs.getString("password"));

		String roleStr = rs.getString("role");

		user.setRole(parseRole(roleStr));
		return user;
	}
	private Role parseRole(String role) {

		if (role == null)
			return null;

		try {
			return Role.valueOf(role.trim().toUpperCase());
		} catch (Exception e) {
			throw new IllegalArgumentException("Invalid role in DB: " + role);
		}
	}

	public boolean changePassword(String username, String newPassword) {
		String sql = "UPDATE users SET password = ? WHERE username = ? ";
		try (Connection conn = new DatabaseConnection().getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, newPassword);
			ps.setString(2, username);

			return ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
}