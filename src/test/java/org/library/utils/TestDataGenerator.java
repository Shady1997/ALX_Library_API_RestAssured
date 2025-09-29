/*
 * Author: Shady Ahmed
 * Date: 2025-09-27
 * Project: Mobile Banking API Testing using RestAssured (E2E)
 * My Linked-in: https://www.linkedin.com/in/shady-ahmed97/.
 */
// TestDataGenerator.java
package org.library.utils;

import com.github.javafaker.Faker;
import org.library.dto.BookDto;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import java.util.Locale;

public class TestDataGenerator {

    private static final Faker faker = new Faker(Locale.US);
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    // Book data generators
    public static BookDto generateValidBook() {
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