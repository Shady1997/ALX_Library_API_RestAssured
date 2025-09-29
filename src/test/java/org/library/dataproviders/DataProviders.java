/*
 * Author: Shady Ahmed
 * Date: 2025-09-27
 * Project: Mobile Banking API Testing using RestAssured (E2E)
 * My Linked-in: https://www.linkedin.com/in/shady-ahmed97/.
 */
package org.library.dataproviders;

import com.github.javafaker.Faker;
import org.library.dto.BookDto;
import org.testng.annotations.DataProvider;

import java.time.ZoneId;

public class DataProviders {

    private static final Faker faker = new Faker();

    @DataProvider(name = "validBookData")
    public static Object[][] validBookData() {
        return new Object[][]{
                {createValidBookDto()}
        };
    }

    @DataProvider(name = "invalidBookData")
    public static Object[][] invalidBookData() {
        return new Object[][]{
                // Empty title and invalid ISBN
                {BookDto.builder().title("").author("John Doe").isbn("abc").releaseDate("2025-01-01").build()},

                // Null author
                {BookDto.builder().title("Test Book").author(null).isbn("1234567890").releaseDate("2025-01-01").build()},

                // Empty ISBN
                {BookDto.builder().title("Another Book").author("Jane Doe").isbn("").releaseDate("2025-01-01").build()},

                // Invalid release date format
                {BookDto.builder().title("Book Title").author("Author").isbn("1234567890").releaseDate("01-01-2025").build()},

                // All fields empty
                {BookDto.builder().title("").author("").isbn("").releaseDate("").build()},

                // Null title
                {BookDto.builder().title(null).author("Author").isbn("1234567890").releaseDate("2025-01-01").build()},
        };
    }

    // helper methods
    public static BookDto createValidBookDto() {
        return BookDto.builder()
                .title(faker.book().title())
                .author(faker.book().author())
                .isbn(faker.number().digits(10))
                .releaseDate(faker.date().birthday().toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate()
                        .toString())
                .build();
    }
}