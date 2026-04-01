package com.videorental;

import static java.lang.Math.max;

public class Movie {
	public static final int REGULAR = 0;
	public static final int NEW_RELEASE = 1;
	public static final int CHILDRENS = 2;

	private String title;
	private int priceCode;

	public Movie(String title, int priceCode) {
		this.title = title;
		this.priceCode = priceCode;
	}

	public int getPriceCode() {
		return priceCode;
	}

	public void setPriceCode(int arg) {
		priceCode = arg;
	}

	public String getTitle() {
		return title;
	}

	public double getChargeFor(int daysRent) {
		switch (getPriceCode()) {
			case Movie.REGULAR: 	return 2 + 1.5 * max(0, daysRent-2);
			case Movie.NEW_RELEASE: return 3 * daysRent;
			case Movie.CHILDRENS: 	return 1.5 + 1.5 * max(0, daysRent-3);
			default: return 0;
		}
	}

	public int getFrequentRenterPointFor(int daysRent) {
		if ((getPriceCode() == Movie.NEW_RELEASE) && daysRent > 1)
			return 2;
		else
			return 1;
	}
}