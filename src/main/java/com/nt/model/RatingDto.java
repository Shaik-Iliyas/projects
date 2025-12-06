package com.nt.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RatingDto {
 private Long customerid;
 private Long bookid;
 private int rate;
 private String reviewText;
 public Long getCustomerid() {
	return customerid;
 }
 public void setCustomerid(Long customerid) {
	this.customerid = customerid;
 }
 public Long getBookid() {
	return bookid;
 }
 public void setBookid(Long bookid) {
	this.bookid = bookid;
 }
 public int getRate() {
	return rate;
 }
 public void setRate(int rate) {
	this.rate = rate;
 }
 public String getReviewText() {
	return reviewText;
 }
 public void setReviewText(String reviewText) {
	this.reviewText = reviewText;
 }
 
 
}
