package com.hkt.erp_pos.repository;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.hkt.erp_pos.common.DatabaseConnection;
import com.hkt.erp_pos.model.Product;

public class ProductRepository {

    public boolean save(Product product) {

        String sql = """
                INSERT INTO products(name, price, quantity, description)
                VALUES (?, ?, ?, ?)
                """;

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, product.getName());
            ps.setDouble(2, product.getPrice());
            ps.setInt(3, product.getQuantity());
            ps.setString(4, product.getDescription());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    public List<Product> findAll(){
    	List<Product> products = new ArrayList<Product>();
    	String sql = "select * from products ";
    
    	try ( Connection conn = DatabaseConnection.getConnection();
    			PreparedStatement ps = conn.prepareStatement(sql);
    			ResultSet rs = ps.executeQuery()){
    		while (rs.next()) {
    			Product product = new Product();
    			product.setId(rs.getInt("id"));
    			product.setName(rs.getString("name"));
    			product.setPrice(rs.getDouble("price"));
    			product.setQuantity(rs.getInt("quantity"));
    			product.setDescription(rs.getString("description"));
    			
    			products.add(product);
    			
    		}
    	}catch (Exception e) {
    		e.printStackTrace();
    	}
    	return products;
    }
    public boolean update (Product product) {
    	String sql = """
    			update products 
    			set name = ? , price = ? , quantity = ? , description = ? 
    			where id = ? 
    			""";
    	try ( Connection conn = DatabaseConnection.getConnection();
    			PreparedStatement ps = conn.prepareStatement(sql)){
    		ps.setString(1, product.getName());
    		ps.setDouble(2, product.getPrice());
    		ps.setInt(3, product.getId());
    		ps.setString(4, product.getDescription());
    		ps.setInt(4, product.getId());
    		
    		
    		return ps.executeUpdate() > 0 ;
    	}catch (Exception e ) {
    		return false ; 
    	}
    }
    
    
}