package com.videorental;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Customer {
	private String name;
	private List<Rental> rentals = new ArrayList<>();

	public Customer(String name) {
		this.name = name;
	}

	public void addRental(Rental rental) {
		rentals.add(rental);
	}

	public String getName() {
		return name;
	}

	public String statement() {
		String result = "Rental Record for " + getName() + "\n";
		result += getRentalLineReport();
		result += "Amount owed is " + getTotalAmount(rentals) + "\n";
		result += "You earned " + getTotalFrequentRenterPoints(rentals) + " frequent renter pointers";

		return result;
	}

	private String getRentalLineReport() {
		String result = "";
		for(Rental each : rentals) {
			result += "\t" +  String.valueOf(each.getCharge()) + "(" + each.getMovie().getTitle() + ")" + "\n";
		}
		return result;
	}

	private double getTotalAmount(List<Rental> rental) {
		double totalAmount = 0;
		for(Rental each : rentals) {
			totalAmount += each.getCharge();
		}
		return totalAmount;
	}

	private int getTotalFrequentRenterPoints(List<Rental> rentals) {
		int totalFrequentRenterPoints = 0;
		for(Rental each : rentals) {
			totalFrequentRenterPoints += each.getFrequentRenterPoints();
		}
		return totalFrequentRenterPoints;
	}


}