package com.example.model;

public class Courses {
	
	private String couseid;
	private String title;
	private String trainer;
	private double price;
	
	public Courses() {
	}

	public String getCouseid() {
		return couseid;
	}

	public void setCouseid(String couseid) {
		this.couseid = couseid;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getTrainer() {
		return trainer;
	}

	public void setTrainer(String trainer) {
		this.trainer = trainer;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Courses [couseid=" + couseid + ", title=" + title + ", trainer=" + trainer + ", price=" + price + "]";
	}
	
	
}
