package com.nt.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class OrderModuleDto {
   private Long customerid;
   private List<String> title;
   
   public Long getCustomerid() {
	return customerid;
   }
   public void setCustomerid(Long customerid) {
	this.customerid = customerid;
   }
   public List<String> getTitle() {
	return title;
   }
   public void setTitle(List<String> title) {
	this.title = title;
   }
   
   
}
