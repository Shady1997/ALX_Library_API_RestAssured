/*
 * Author: Shady Ahmed
 * Date: 2025-09-27
 * Project: Mobile Banking API Testing using RestAssured (E2E)
 * My Linked-in: https://www.linkedin.com/in/shady-ahmed97/.
 */
package org.library.utils;

import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.InputStream;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchema;

public class SchemaValidator {

    private static final Logger logger = LogManager.getLogger(SchemaValidator.class);

    public static void validateSchema(Response response, String schemaFileName) {
        try {
            InputStream schemaStream = SchemaValidator.class.getClassLoader()
                    .getResourceAsStream("schemas/" + schemaFileName);

            if (schemaStream == null) {
                throw new RuntimeException("Schema file not found: " + schemaFileName);
            }

            response.then().body(matchesJsonSchema(schemaStream));
            logger.info("Schema validation passed for: " + schemaFileName);

        } catch (Exception e) {
            logger.error("Schema validation failed for: " + schemaFileName + " - " + e.getMessage());
            throw new AssertionError("Schema validation failed: " + e.getMessage(), e);
        }
    }

}