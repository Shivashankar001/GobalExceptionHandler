package com.SPM.POJO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductDetails {
	@Min(value=0 , message="Id can not be negative")
	@NotNull
	private int id;
	@NotBlank
	private String name;
	@NotNull
	@Min(value=0 , message="price can not be negative")
	private double price;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public ProductDetails(@Min(0) @NotNull int id, @NotBlank String name, @NotNull @Min(0) double price) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
	}
	public ProductDetails() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "ProductDetails [id=" + id + ", name=" + name + ", price=" + price + "]";
	}
	
	
	
}
