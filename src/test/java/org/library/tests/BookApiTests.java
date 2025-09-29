/*
 * Author: Shady Ahmed
 * Date: 2025-09-27
 * Project: Mobile Banking API Testing using RestAssured (E2E)
 * My Linked-in: https://www.linkedin.com/in/shady-ahmed97/.
 */
package org.library.tests;

import io.qameta.allure.*;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.library.base.BaseTest;
import org.library.dataproviders.DataProviders;
import org.library.dto.BookDto;
import org.library.pojo.Book;
import org.library.services.BookApiService;
import org.library.utils.RetryAnalyzer;
import org.library.utils.SchemaValidator;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Library API")
@Feature("Book Management")
public class BookApiTests extends BaseTest {

    private static final Logger logger = LogManager.getLogger(BookApiTests.class);

    @Test(dataProvider = "validBookData", dataProviderClass = DataProviders.class,
            retryAnalyzer = RetryAnalyzer.class)
    @Story("Create Book")
    @Description("Test creating a new Book with valid data")
    @Severity(SeverityLevel.CRITICAL)
    public void testCreateBookWithValidData(BookDto bookDto) {
        logger.info("Testing book creation with valid data");

        Response response = BookApiService.createBook(requestSpec, bookDto);

        // Assert status code
        Assert.assertEquals(response.getStatusCode(), 201, "Book creation should return 201");

        // Schema validation
        SchemaValidator.validateSchema(response,"book-schema.json");

        // Response validation
        Book createdBook = response.as(Book.class);
        Assert.assertNotNull(createdBook.getId(), "Book ID should not be null");
        Assert.assertEquals(createdBook.getAuthor(), bookDto.getAuthor(), "Author should match");
        Assert.assertEquals(createdBook.getTitle(), bookDto.getTitle(), "Title should match");

        logger.info("Book created successfully with ID: " + createdBook.getId());
    }
}