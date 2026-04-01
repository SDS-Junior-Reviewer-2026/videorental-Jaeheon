package com.videorental;

import static java.lang.Math.max;

public class RegularMovie extends Movie {
    public RegularMovie(String title) {
        super(title, Movie.REGULAR);
    }

    @Override
    public double getChargeFor(int daysRent) {
        return 2 + 1.5 * max(0, daysRent-2);
    }

    @Override
    public int getFrequentRenterPointFor(int daysRent) {
        return 1;
    }
}
