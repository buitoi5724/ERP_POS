package com.hkt.erp_pos.model;

public class Product {
 private int id ;
 private String name ;
  private double price;
  private int quantity ;
  private String description ;
  
  public Product() {
	  
  }
  public Product( int id , String name , double price , int quantity , String sesription ) {
	  this.id = id ;
	  this.name = name ; 
	  this.price = price ;
	  this.quantity = quantity ;
	  this.description = sesription ;
	  
  }
/**
 * @return the id
 */
public int getId() {
	return id;
}
/**
 * @param id the id to set
 */
public void setId(int id) {
	this.id = id;
}
/**
 * @return the name
 */
public String getName() {
	return name;
}
/**
 * @param name the name to set
 */
public void setName(String name) {
	this.name = name;
}
/**
 * @return the price
 */
public double getPrice() {
	return price;
}
/**
 * @param price the price to set
 */
public void setPrice(double price) {
	this.price = price;
}
/**
 * @return the quantity
 */
public int getQuantity() {
	return quantity;
}
/**
 * @param quantity the quantity to set
 */
public void setQuantity(int quantity) {
	this.quantity = quantity;
}
/**
 * @return the sescription
 */
public String getDescription() {
	return description;
}
/**
 * @param sescription the sescription to set
 */
public void setDescription(String sescription) {
	this.description = sescription;
}
  
}
