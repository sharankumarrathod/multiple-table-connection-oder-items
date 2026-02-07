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
	
	private String oderStatus;
	
	@OneToMany(mappedBy = "order", 
             cascade = CascadeType.ALL, 
             orphanRemoval = true,
             fetch = FetchType.LAZY)
  private List<OrderItemEntity> items = new ArrayList<>();

  // helper method
  public void addItem(OrderItemEntity item) {
      items.add(item);
      item.setOrder(this);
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
