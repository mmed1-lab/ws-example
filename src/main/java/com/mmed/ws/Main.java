package com.mmed.ws;

import com.mmed.ws.service.ProductServiceDefault;
import jakarta.xml.ws.Endpoint;

public class Main {

    public Main() {
        startServer();
    }

    void startServer() {
        String url = "http://0.0.0.0:8787/product-ws";
        Endpoint.publish(url, new ProductServiceDefault());
        System.out.println("The service is published on " + url + " ...");
    }

    static void main() {
        new Main();
    }
}
