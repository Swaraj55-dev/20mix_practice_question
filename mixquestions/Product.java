package com.mixquestions;

public class Product {
	private double price;
    private double discount;

    public void setPrice(double price) {
        this.price = price;
    }
    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getFinalPrice() {
        return price - (price * discount / 100);
    }
}
