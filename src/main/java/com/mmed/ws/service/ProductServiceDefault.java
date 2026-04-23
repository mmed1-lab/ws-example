package com.mmed.ws.service;

import com.mmed.ws.model.Product;
import jakarta.jws.WebService;

import java.util.List;
import java.util.Vector;

@WebService(serviceName = "product-ws",
        name = "product-service",
        endpointInterface = "com.mmed.ws.service.ProductService"
)
public class ProductServiceDefault implements ProductService {

    private final List<Product> products;

    public ProductServiceDefault() {
        products = new Vector<>();
        int n = (int) (Math.random() * 10 + 1);
        for (int i = 0; i < n; i++) products.add(new Product());
    }

    @Override
    public void addProduct(Product p) {
        products.add(p);
    }

    @Override
    public Product findProductById(int id) {
        for (Product product : products) {
            if (product.getId() == id)
                return product;
        }
        return null;
    }

    @Override
    public List<Product> getAllProducts() {
        return products;
    }
}
