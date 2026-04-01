package com.videorental;

import static java.lang.Math.max;

class Rental {
	private Movie movie;
	private int daysRented;

	public Rental(Movie movie, int daysRented) {
		this.movie = movie;
		this.daysRented = daysRented;
	}

	public int getDaysRented() {
		return daysRented;
	}

	public Movie getMovie() {
		return movie;
	}

	public double getCharge() {
		Movie movie = getMovie();
		return movie.getChargeFor(getDaysRented());
	}


	public int getFrequentRenterPoints() {
		Movie movie = getMovie();
		return movie.getFrequentRenterPointFor(getDaysRented());
	}


}