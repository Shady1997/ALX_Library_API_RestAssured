/*
 * Author: Shady Ahmed
 * Date: 2025-09-27
 * Project: Mobile Banking API Testing using RestAssured (E2E)
 * My Linked-in: https://www.linkedin.com/in/shady-ahmed97/.
 */
package org.library.services;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.library.dto.BookDto;


public class BookApiService {

    private static final Logger logger = LogManager.getLogger(BookApiService.class);
    private static final String BOOKS_ENDPOINT = "/books";

    @Step("Create new book")
    public static Response createBook(RequestSpecification requestSpec, BookDto bookDto) {
        logger.info("Creating book with title: " + bookDto.getTitle());

        Response response = requestSpec
                .body(bookDto)
                .when()
                .post(BOOKS_ENDPOINT)
                .then()
                .extract()
                .response();

        logger.info("Book creation response status: " + response.getStatusCode());
        return response;
    }

//    @Step("Get user by ID: {userId}")
//    public static Response getUserById(RequestSpecification requestSpec, Long userId) {
//        logger.info("Getting user by ID: " + userId);
//
//        Response response = requestSpec
//                .when()
//                .get(BOOKS_ENDPOINT + "/" + userId)
//                .then()
//                .extract()
//                .response();
//
//        logger.info("Get user by ID response status: " + response.getStatusCode());
//        return response;
//    }
//
//    @Step("Get all users")
//    public static Response getAllUsers(RequestSpecification requestSpec) {
//        logger.info("Getting all users");
//
//        Response response = requestSpec
//                .when()
//                .get(BOOKS_ENDPOINT)
//                .then()
//                .extract()
//                .response();
//
//        logger.info("Get all users response status: " + response.getStatusCode());
//        return response;
//    }
//
//    @Step("Update user with ID: {userId}")
//    public static Response updateUser(RequestSpecification requestSpec, Long userId, BookDto bookDto) {
//        logger.info("Updating user with ID: " + userId);
//
//        Response response = requestSpec
//                .body(bookDto)
//                .when()
//                .put(BOOKS_ENDPOINT + "/" + userId)
//                .then()
//                .extract()
//                .response();
//
//        logger.info("Update user response status: " + response.getStatusCode());
//        return response;
//    }
//
//    @Step("Delete user with ID: {userId}")
//    public static Response deleteUser(RequestSpecification requestSpec, Long userId) {
//        logger.info("Deleting user with ID: " + userId);
//
//        Response response = requestSpec
//                .when()
//                .delete(BOOKS_ENDPOINT + "/" + userId)
//                .then()
//                .extract()
//                .response();
//
//        logger.info("Delete user response status: " + response.getStatusCode());
//        return response;
//    }
//
//    @Step("Get user by username: {username}")
//    public static Response getUserByUsername(RequestSpecification requestSpec, String username) {
//        logger.info("Getting user by username: " + username);
//
//        Response response = requestSpec
//                .when()
//                .get(BOOKS_ENDPOINT + "/username/" + username)
//                .then()
//                .extract()
//                .response();
//
//        logger.info("Get user by username response status: " + response.getStatusCode());
//        return response;
//    }
}