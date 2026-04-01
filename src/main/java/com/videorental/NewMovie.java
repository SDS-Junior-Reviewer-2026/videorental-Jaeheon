package com.videorental;

import static java.lang.Math.max;

public class NewMovie extends Movie {
    public NewMovie(String title) {
        super(title, Movie.NEW_RELEASE);
    }

    @Override
    public double getChargeFor(int daysRent) {
        return 3 * daysRent;
    }

    @Override
    public int getFrequentRenterPointFor(int daysRent) {
        return daysRent > 1 ? 2 : 1;
    }
}
