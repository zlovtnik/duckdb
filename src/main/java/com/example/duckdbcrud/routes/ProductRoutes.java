package com.example.duckdbcrud.routes;

import com.example.duckdbcrud.model.Product;
import com.example.duckdbcrud.service.ProductService;
import com.example.duckdbcrud.exception.ProductNotFoundException;

import java.util.logging.Logger;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.rest.RestBindingMode;
import org.apache.camel.model.rest.RestParamType;
import org.springframework.stereotype.Component;

@Component
public class ProductRoutes extends RouteBuilder {
    
    // Constants
    private static final String CONTENT_TYPE = "Content-Type";
    private static final String APPLICATION_JSON = "application/json";
    private static final String HTTP_RESPONSE_CODE = "HTTP_RESPONSE_CODE";
    private static final String SUCCESS_MESSAGE = "Success";
    private static final String PRODUCT_NOT_FOUND = "Product not found";
    private static final String PRODUCT_ID_PATH = "/{id}";
    private static final String PRODUCT_ID_DESC = "Product ID";
    private static final String HEADER_ID = "${header.id}";
    
    private final ProductService productService;
    
    public ProductRoutes(ProductService productService) {
        this.productService = productService;
    }
    
    @Override
    public void configure() throws Exception {

        Logger logger = Logger.getLogger(ProductRoutes.class.getName());

        // Global exception handling
        onException(ProductNotFoundException.class)
            .handled(true)
            .setHeader(CONTENT_TYPE, constant(APPLICATION_JSON))
            .setHeader(HTTP_RESPONSE_CODE, constant(404))
            .setBody(simple("{\"error\": \"Product not found\", \"message\": \"${exception.message}\"}"));
            
        onException(IllegalArgumentException.class)
            .handled(true)
            .setHeader(CONTENT_TYPE, constant(APPLICATION_JSON))
            .setHeader(HTTP_RESPONSE_CODE, constant(400))
            .setBody(simple("{\"error\": \"Bad request\", \"message\": \"${exception.message}\"}"));
            
        onException(Exception.class)
            .log("Unhandled exception occurred")
            .handled(true)
            .setHeader(CONTENT_TYPE, constant(APPLICATION_JSON))
            .setHeader(HTTP_RESPONSE_CODE, constant(500))
            .setBody(simple("{\"error\": \"Internal server error\", \"message\": \"${exception.message}\"}"));
        
        // REST configuration
        restConfiguration()
            .component("servlet")
            .bindingMode(RestBindingMode.json)
            .dataFormatProperty("prettyPrint", "true");
        
        // REST endpoints
        rest("/products")
            .description("Product management operations")
            .produces(APPLICATION_JSON)
            .consumes(APPLICATION_JSON)
            
            // GET /api/products - Get all products
            .get()
                .description("Get all products")
                .responseMessage()
                    .code(200).message(SUCCESS_MESSAGE).endResponseMessage()
                .to("direct:getAllProducts")
            
            // GET /api/products/{id} - Get product by ID
            .get(PRODUCT_ID_PATH)
                .description("Get product by ID")
                .param()
                    .name("id").type(RestParamType.path)
                    .description(PRODUCT_ID_DESC).dataType("long").endParam()
                .responseMessage()
                    .code(200).message(SUCCESS_MESSAGE).endResponseMessage()
                .responseMessage()
                    .code(404).message(PRODUCT_NOT_FOUND).endResponseMessage()
                .to("direct:getProductById")
            
            // POST /api/products - Create new product
            .post()
                .description("Create new product")
                .type(Product.class)
                .responseMessage()
                    .code(201).message("Product created").endResponseMessage()
                .responseMessage()
                    .code(400).message("Invalid input").endResponseMessage()
                .to("direct:createProduct")
            
            // PUT /api/products/{id} - Update product
            .put(PRODUCT_ID_PATH)
                .description("Update product")
                .param()
                    .name("id").type(RestParamType.path)
                    .description(PRODUCT_ID_DESC).dataType("long").endParam()
                .type(Product.class)
                .responseMessage()
                    .code(200).message("Product updated").endResponseMessage()
                .responseMessage()
                    .code(404).message(PRODUCT_NOT_FOUND).endResponseMessage()
                .to("direct:updateProduct")
            
            // DELETE /api/products/{id} - Delete product
            .delete(PRODUCT_ID_PATH)
                .description("Delete product")
                .param()
                    .name("id").type(RestParamType.path)
                    .description(PRODUCT_ID_DESC).dataType("long").endParam()
                .responseMessage()
                    .code(204).message("Product deleted").endResponseMessage()
                .responseMessage()
                    .code(404).message(PRODUCT_NOT_FOUND).endResponseMessage()
                .to("direct:deleteProduct")
            
            // GET /api/products/search - Search products by name
            .get("/search")
                .description("Search products by name")
                .param()
                    .name("name").type(RestParamType.query)
                    .description("Product name to search").dataType("string").endParam()
                .responseMessage()
                    .code(200).message(SUCCESS_MESSAGE).endResponseMessage()
                .to("direct:searchProducts");
        
        // Route implementations
        from("direct:getAllProducts")
            .log("Getting all products")
            .bean(productService, "getAllProducts")
            .setHeader(HTTP_RESPONSE_CODE, constant(200));
        
        from("direct:getProductById")
            .log("Getting product by ID: ${header.id}")
            .setBody(simple(HEADER_ID))
            .bean(productService, "getProductById")
            .choice()
                .when(body().isNull())
                    .throwException(new ProductNotFoundException(PRODUCT_NOT_FOUND))
                .otherwise()
                    .setHeader(HTTP_RESPONSE_CODE, constant(200));
        
        from("direct:createProduct")
            .log("Creating new product: ${body}")
            .bean(productService, "createProduct")
            .setHeader(HTTP_RESPONSE_CODE, constant(201));
        
        from("direct:updateProduct")
            .log("Updating product with ID: ${header.id}")
            .setProperty("productId", simple(HEADER_ID))
            .bean(productService, "updateProduct(${exchangeProperty.productId}, ${body})")
            .setHeader(HTTP_RESPONSE_CODE, constant(200));
        
        from("direct:deleteProduct")
            .log("Deleting product with ID: ${header.id}")
            .setBody(simple(HEADER_ID))
            .bean(productService, "deleteProduct")
            .setHeader(HTTP_RESPONSE_CODE, constant(204))
            .setBody(constant((Object) null));
        
        from("direct:searchProducts")
            .log("Searching products with name: ${header.name}")
            .setBody(simple("${header.name}"))
            .bean(productService, "searchProductsByName")
            .setHeader(HTTP_RESPONSE_CODE, constant(200));
    }
}
