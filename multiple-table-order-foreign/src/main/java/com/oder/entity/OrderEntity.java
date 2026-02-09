package com.oder.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "zepto_oredr")
public class OrderEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int OderId;
	
	private String oderStatus;// "created" -->from postman direct to request body
	
	
	
	
	
	@OneToMany(mappedBy = "order",  // this is foreign key for next table to OrderItemEntity
             cascade = CascadeType.ALL, 
             orphanRemoval = true,
             fetch = FetchType.LAZY)
  private List<OrderItemEntity> items = new ArrayList<>();
	
	//example OrderItemEntity em1= new OrderItemEntity("lapto",1256,1,1);

	
	//item.add();
	
	
	
	
	
  // helper method
  public void addItem(OrderItemEntity orderitementity) {
      items.add(orderitementity);		
      orderitementity.setOrder(this);
  }

  public int getOderId() {
	return OderId;
  }

  public void setOderId(int oderId) {
	OderId = oderId;
  }

  public String getOderStatus() {
	return oderStatus;
  }

  public void setOderStatus(String oderStatus) {
	this.oderStatus = oderStatus;
  }

  public List<OrderItemEntity> getItems() {
	return items;
  }

  public void setItems(List<OrderItemEntity> items) {
	this.items = items;
  }

	
	
	
}
