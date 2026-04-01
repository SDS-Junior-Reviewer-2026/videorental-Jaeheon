package com.videorental;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class CustomerTest {

    private final String CUSTOMER_NAME = "john";
    private final String EMPTY_CUSTOMER_NAME = "NAME_NOT_IMPORTANT";

    private final String REGULAR_MOVIE_TITLE = "regular movie";
    private final String CHILD_MOVIE_TITLE = "child movie";
    private final String NEW_MOVIE_TITLE = "new movie";
    private final String UNUSED_TITLE = "TITLE_NOT_IMPORTANT";

    @Test
    public void statementForNoRental() {
        Customer customer = new Customer(EMPTY_CUSTOMER_NAME);

        assertThat(customer.statement()).isEqualTo(
                "Rental Record for NAME_NOT_IMPORTANT\n"
                        + "Amount owed is 0.0\n"
                        + "You earned 0 frequent renter pointers"
        );
    }

    @Test
    public void statementForNewReleaseMovieRentalMoreThan1Day() {
        Customer customer = new Customer(EMPTY_CUSTOMER_NAME);
        Movie movie = new Movie(UNUSED_TITLE, Movie.NEW_RELEASE);
        int daysRented = 2;
        Rental rental = new Rental(movie, daysRented);
        customer.addRental(rental);

        assertThat(customer.statement()).isEqualTo(
                "Rental Record for NAME_NOT_IMPORTANT\n"
                        + "\t6.0(TITLE_NOT_IMPORTANT)\n"
                        + "Amount owed is 6.0\n"
                        + "You earned 2 frequent renter pointers"
        );
    }

    @Test
    public void statementForFewMovieRental() {
        Customer customer = new Customer(EMPTY_CUSTOMER_NAME);

        Movie regularMovie = new Movie(UNUSED_TITLE, Movie.REGULAR);
        Movie newReleaseMovie = new Movie(UNUSED_TITLE, Movie.NEW_RELEASE);
        Movie childrensMovie = new Movie(UNUSED_TITLE, Movie.CHILDRENS);

        customer.addRental(new Rental(regularMovie, 1));
        customer.addRental(new Rental(newReleaseMovie, 4));
        customer.addRental(new Rental(childrensMovie, 4));

        assertThat(customer.statement()).isEqualTo(
                "Rental Record for NAME_NOT_IMPORTANT\n"
                        + "\t2.0(TITLE_NOT_IMPORTANT)\n"
                        + "\t12.0(TITLE_NOT_IMPORTANT)\n"
                        + "\t3.0(TITLE_NOT_IMPORTANT)\n"
                        + "Amount owed is 17.0\n"
                        + "You earned 4 frequent renter pointers"
        );
    }

    @Test
    void reg_rent_a_day() {
        Customer customer = new Customer(CUSTOMER_NAME);

        customer.addRental(new Rental(new Movie(REGULAR_MOVIE_TITLE, Movie.REGULAR), 1));

         
        assertThat(customer.statement()).isEqualTo(
                "Rental Record for john\n" +
                        "\t2.0(regular movie)\n" +
                        "Amount owed is 2.0\n" +
                        "You earned 1 frequent renter pointers"
        );
    }

    @Test
    void reg_rent_two_days() {
        Customer customer = new Customer(CUSTOMER_NAME);

        customer.addRental(new Rental(new Movie(REGULAR_MOVIE_TITLE, Movie.REGULAR), 2));
        
        assertThat(customer.statement()).isEqualTo(
                "Rental Record for john\n" +
                        "\t2.0(regular movie)\n" +
                        "Amount owed is 2.0\n" +
                        "You earned 1 frequent renter pointers"
        );
    }

    @Test
    void reg_rent_three_days() {
        Customer customer = new Customer(CUSTOMER_NAME);

        customer.addRental(new Rental(new Movie(REGULAR_MOVIE_TITLE, Movie.REGULAR), 3));

         
        assertThat(customer.statement()).isEqualTo(
                "Rental Record for john\n" +
                        "\t3.5(regular movie)\n" +
                        "Amount owed is 3.5\n" +
                        "You earned 1 frequent renter pointers"
        );
    }

    @Test
    void reg_rent_long_days() {
        Customer customer = new Customer(CUSTOMER_NAME);

        customer.addRental(new Rental(new Movie(REGULAR_MOVIE_TITLE, Movie.REGULAR), 10));

         
        assertThat(customer.statement()).isEqualTo(
                "Rental Record for john\n" +
                        "\t14.0(regular movie)\n" +
                        "Amount owed is 14.0\n" +
                        "You earned 1 frequent renter pointers"
        );
    }

    @Test
    void new_rent_a_day() {
        Customer customer = new Customer(CUSTOMER_NAME);

        customer.addRental(new Rental(new Movie(NEW_MOVIE_TITLE, Movie.NEW_RELEASE), 1));

         
        assertThat(customer.statement()).isEqualTo(
                "Rental Record for john\n" +
                        "\t3.0(new movie)\n" +
                        "Amount owed is 3.0\n" +
                        "You earned 1 frequent renter pointers"
        );
    }

    @Test
    void new_rent_two_days() {
        Customer customer = new Customer(CUSTOMER_NAME);

        customer.addRental(new Rental(new Movie(NEW_MOVIE_TITLE, Movie.NEW_RELEASE), 2));

         
        assertThat(customer.statement()).isEqualTo(
                "Rental Record for john\n" +
                        "\t6.0(new movie)\n" +
                        "Amount owed is 6.0\n" +
                        "You earned 2 frequent renter pointers"
        );
    }

    @Test
    void new_rent_long_days() {
        Customer customer = new Customer(CUSTOMER_NAME);

        customer.addRental(new Rental(new Movie(NEW_MOVIE_TITLE, Movie.NEW_RELEASE), 10));

         
        assertThat(customer.statement()).isEqualTo(
                "Rental Record for john\n" +
                        "\t30.0(new movie)\n" +
                        "Amount owed is 30.0\n" +
                        "You earned 2 frequent renter pointers"
        );
    }

    @Test
    void child_rent_a_day() {
        Customer customer = new Customer(CUSTOMER_NAME);

        customer.addRental(new Rental(new Movie(CHILD_MOVIE_TITLE, Movie.CHILDRENS), 1));

         
        assertThat(customer.statement()).isEqualTo(
                "Rental Record for john\n" +
                        "\t1.5(child movie)\n" +
                        "Amount owed is 1.5\n" +
                        "You earned 1 frequent renter pointers"
        );
    }

    @Test
    void child_rent_three_days() {
        Customer customer = new Customer(CUSTOMER_NAME);

        customer.addRental(new Rental(new Movie(CHILD_MOVIE_TITLE, Movie.CHILDRENS), 3));

         
        assertThat(customer.statement()).isEqualTo(
                "Rental Record for john\n" +
                        "\t1.5(child movie)\n" +
                        "Amount owed is 1.5\n" +
                        "You earned 1 frequent renter pointers"
        );
    }

    @Test
    void child_rent_four_days() {
        Customer customer = new Customer(CUSTOMER_NAME);

        customer.addRental(new Rental(new Movie(CHILD_MOVIE_TITLE, Movie.CHILDRENS), 4));

         
        assertThat(customer.statement()).isEqualTo(
                "Rental Record for john\n" +
                        "\t3.0(child movie)\n" +
                        "Amount owed is 3.0\n" +
                        "You earned 1 frequent renter pointers"
        );
    }

    @Test
    void child_rent_long_days() {
        Customer customer = new Customer(CUSTOMER_NAME);

        customer.addRental(new Rental(new Movie(CHILD_MOVIE_TITLE, Movie.CHILDRENS), 10));

         
        assertThat(customer.statement()).isEqualTo(
                "Rental Record for john\n" +
                        "\t12.0(child movie)\n" +
                        "Amount owed is 12.0\n" +
                        "You earned 1 frequent renter pointers"
        );
    }

    @Test
    void reg_child_both_at_boundary() {
        Customer customer = new Customer(CUSTOMER_NAME);

        customer.addRental(new Rental(new Movie(REGULAR_MOVIE_TITLE, Movie.REGULAR), 2));
        customer.addRental(new Rental(new Movie(CHILD_MOVIE_TITLE, Movie.CHILDRENS), 3));

         
        assertThat(customer.statement()).isEqualTo(
                "Rental Record for john\n" +
                        "\t2.0(regular movie)\n" +
                        "\t1.5(child movie)\n" +
                        "Amount owed is 3.5\n" +
                        "You earned 2 frequent renter pointers"
        );
    }

    @Test
    void reg_child_both_just_over_boundary() {
        Customer customer = new Customer(CUSTOMER_NAME);

        customer.addRental(new Rental(new Movie(REGULAR_MOVIE_TITLE, Movie.REGULAR), 3));
        customer.addRental(new Rental(new Movie(CHILD_MOVIE_TITLE, Movie.CHILDRENS), 4));

         
        assertThat(customer.statement()).isEqualTo(
                "Rental Record for john\n" +
                        "\t3.5(regular movie)\n" +
                        "\t3.0(child movie)\n" +
                        "Amount owed is 6.5\n" +
                        "You earned 2 frequent renter pointers"
        );
    }

    @Test
    void reg_at_boundary_child_just_over_boundary() {
        Customer customer = new Customer(CUSTOMER_NAME);

        customer.addRental(new Rental(new Movie(REGULAR_MOVIE_TITLE, Movie.REGULAR), 2));
        customer.addRental(new Rental(new Movie(CHILD_MOVIE_TITLE, Movie.CHILDRENS), 4));

         
        assertThat(customer.statement()).isEqualTo(
                "Rental Record for john\n" +
                        "\t2.0(regular movie)\n" +
                        "\t3.0(child movie)\n" +
                        "Amount owed is 5.0\n" +
                        "You earned 2 frequent renter pointers"
        );
    }

    @Test
    void reg_just_over_boundary_child_at_boundary() {
        Customer customer = new Customer(CUSTOMER_NAME);

        customer.addRental(new Rental(new Movie(REGULAR_MOVIE_TITLE, Movie.REGULAR), 3));
        customer.addRental(new Rental(new Movie(CHILD_MOVIE_TITLE, Movie.CHILDRENS), 3));

         
        assertThat(customer.statement()).isEqualTo(
                "Rental Record for john\n" +
                        "\t3.5(regular movie)\n" +
                        "\t1.5(child movie)\n" +
                        "Amount owed is 5.0\n" +
                        "You earned 2 frequent renter pointers"
        );
    }

    @Test
    void reg_three_days_child_five_days() {
        Customer customer = new Customer(CUSTOMER_NAME);

        customer.addRental(new Rental(new Movie(REGULAR_MOVIE_TITLE, Movie.REGULAR), 3));
        customer.addRental(new Rental(new Movie(CHILD_MOVIE_TITLE, Movie.CHILDRENS), 5));

         
        assertThat(customer.statement()).isEqualTo(
                "Rental Record for john\n" +
                        "\t3.5(regular movie)\n" +
                        "\t4.5(child movie)\n" +
                        "Amount owed is 8.0\n" +
                        "You earned 2 frequent renter pointers"
        );
    }

    @Test
    void reg_and_new_on_point_boundary() {
        Customer customer = new Customer(CUSTOMER_NAME);

        customer.addRental(new Rental(new Movie(REGULAR_MOVIE_TITLE, Movie.REGULAR), 2));
        customer.addRental(new Rental(new Movie(NEW_MOVIE_TITLE, Movie.NEW_RELEASE), 2));

         
        assertThat(customer.statement()).isEqualTo(
                "Rental Record for john\n" +
                        "\t2.0(regular movie)\n" +
                        "\t6.0(new movie)\n" +
                        "Amount owed is 8.0\n" +
                        "You earned 3 frequent renter pointers"
        );
    }

    @Test
    void all_types_mixed_boundary_case() {
        Customer customer = new Customer(CUSTOMER_NAME);

        customer.addRental(new Rental(new Movie(REGULAR_MOVIE_TITLE, Movie.REGULAR), 3));
        customer.addRental(new Rental(new Movie(CHILD_MOVIE_TITLE, Movie.CHILDRENS), 4));
        customer.addRental(new Rental(new Movie(NEW_MOVIE_TITLE, Movie.NEW_RELEASE), 2));

         
        assertThat(customer.statement()).isEqualTo(
                "Rental Record for john\n" +
                        "\t3.5(regular movie)\n" +
                        "\t3.0(child movie)\n" +
                        "\t6.0(new movie)\n" +
                        "Amount owed is 12.5\n" +
                        "You earned 4 frequent renter pointers"
        );
    }
}