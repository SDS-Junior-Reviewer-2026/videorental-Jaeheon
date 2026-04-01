package com.videorental;

import static java.lang.Math.max;

public class ChildMovie extends Movie {
    public ChildMovie(String title) {
        super(title, Movie.CHILDRENS);
    }

    @Override
    public double getChargeFor(int daysRent) {
        return 1.5 + 1.5 * max(0, daysRent-3);
    }

    @Override
    public int getFrequentRenterPointFor(int daysRent) {
        return 1;
    }
}
