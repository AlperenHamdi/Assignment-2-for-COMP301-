
package com.example.product.client;

import com.example.product.Product;
import com.example.product.ProductRequest;
import com.example.product.ProductListRequest;
import com.example.product.ProductListResponse;
import com.example.product.ProductServiceGrpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;

public class ProductClient {

    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {

        ManagedChannel channel = ManagedChannelBuilder
                .forAddress(HOST, PORT)
                .usePlaintext()
                .build();

        try {

            ProductServiceGrpc.ProductServiceBlockingStub stub =
                    ProductServiceGrpc.newBlockingStub(channel);

            System.out.println("Connected to Product Server!");

            System.out.println("\n===== GET PRODUCT =====");

            int[] productIds = {1, 2, 3};

            for (int id : productIds) {

                ProductRequest request = ProductRequest.newBuilder()
                        .setProductId(id)
                        .build();

                Product product = stub.getProduct(request);

                printProduct(product);
            }

            System.out.println("\n===== AVAILABLE PRODUCTS =====");

            ProductListRequest listRequest =
                    ProductListRequest.newBuilder().build();

            ProductListResponse response =
                    stub.getAvailableProducts(listRequest);

            for (Product product : response.getProductsList()) {
                printProduct(product);
            }

            System.out.println("\n===== NOT FOUND TEST =====");

            try {

                ProductRequest invalidRequest =
                        ProductRequest.newBuilder()
                                .setProductId(9999)
                                .build();

                stub.getProduct(invalidRequest);

            } catch (StatusRuntimeException e) {

                if (e.getStatus().getCode() == Status.Code.NOT_FOUND) {

                    System.out.println("NOT_FOUND error handled successfully!");

                } else {
                    throw e;
                }
            }

            System.out.println("\n===== DEADLINE TEST =====");

            ProductServiceGrpc.ProductServiceBlockingStub deadlineStub =
                    stub.withDeadlineAfter(2, TimeUnit.SECONDS);

            try {

                ProductRequest request =
                        ProductRequest.newBuilder()
                                .setProductId(1)
                                .build();

                deadlineStub.getProduct(request);

                System.out.println("Request completed before deadline.");

            } catch (StatusRuntimeException e) {

                if (e.getStatus().getCode() ==
                        Status.Code.DEADLINE_EXCEEDED) {

                    System.out.println("DEADLINE_EXCEEDED handled successfully!");

                } else {
                    throw e;
                }
            }


            System.out.println("\n===== STREAM PRODUCTS =====");

            Iterator<Product> products =
                    stub.streamProducts(listRequest);

            while (products.hasNext()) {

                Product product = products.next();

                System.out.println("\nReceived product:");
                printProduct(product);
            }

            System.out.println("\nStreaming completed!");

        } finally {

            System.out.println("\nClosing channel...");

            channel.shutdown();

            if (!channel.awaitTermination(5, TimeUnit.SECONDS)) {
                channel.shutdownNow();
            }

            System.out.println("Channel closed.");
        }
    }

    private static void printProduct(Product product) {

        System.out.println("---------------------------");
        System.out.println("Product ID: " + product.getProductId());
        System.out.println("Name: " + product.getName());
        System.out.println("Description: " + product.getDescription());
        System.out.println("Price: " + product.getPrice());
        System.out.println("Available: " + product.getAvailable());
        System.out.println("Category: " + product.getCategory());
        System.out.println("Rating: " + product.getRating());
        System.out.println("---------------------------");
    }
}
