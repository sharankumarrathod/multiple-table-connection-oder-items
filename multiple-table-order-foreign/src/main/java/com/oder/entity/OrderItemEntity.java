package com.oder.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_items")
public class OrderItemEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	
	private String productName;
	private Integer price;
	private Integer quantity;
	
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OderId")
	@JsonIgnore
    private OrderEntity orderentity;


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getProductName() {
		return productName;
	}


	public void setProductName(String productName) {
		this.productName = productName;
	}


	public Integer getPrice() {
		return price;
	}


	public void setPrice(Integer price) {
		this.price = price;
	}


	public Integer getQuantity() {
		return quantity;
	}


	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}


	public OrderEntity getOrder() {
		return orderentity;
	}


	public void setOrder(OrderEntity order) {
		this.orderentity = order;
	}


	public OrderEntity getOrderentity() {
		return orderentity;
	}


	public void setOrderentity(OrderEntity orderentity) {
		this.orderentity = orderentity;
	}
	

}
