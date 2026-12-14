
package com.example.product.server;

import com.example.product.repository.ProductRepository;

import io.grpc.Server;
import io.grpc.ServerBuilder;

import java.io.IOException;

public class ProductServer {

    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {

        ProductRepository repository = new ProductRepository();

        ProductServiceImpl productService =
                new ProductServiceImpl(repository);

        Server server = ServerBuilder
                .forPort(PORT)
                .addService(productService)
                .build();

        server.start();

        System.out.println("=================================");
        System.out.println("Product Server started!");
        System.out.println("Server running on port: " + PORT);
        System.out.println("Waiting for client requests...");
        System.out.println("=================================");

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {

            System.out.println("\nShutting down Product Server...");

            server.shutdown();

            try {
                if (!server.awaitTermination(5,
                        java.util.concurrent.TimeUnit.SECONDS)) {
                    server.shutdownNow();
                }
            } catch (InterruptedException e) {
                server.shutdownNow();
                Thread.currentThread().interrupt();
            }

            System.out.println("Product Server stopped.");

        }));

        server.awaitTermination();
    }
}
