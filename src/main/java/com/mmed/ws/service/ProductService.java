package com.mmed.ws.service;

import com.mmed.ws.model.Product;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.List;

@WebService
public interface ProductService {

    @WebMethod
    void addProduct(@WebParam(name = "product") Product p);

    @WebMethod
    Product findProductById(@WebParam(name = "id") int id);

    @WebMethod
    List<Product> getAllProducts();
}
