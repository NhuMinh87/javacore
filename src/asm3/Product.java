package asm3;

public class Product {
    private String productId;

    private String name;

    private Double price;

    public Product(){
    }

    public Product(String productId, String name, Double price){
        this.productId = productId;
        this.name = name;
        this.price = price;
    }
}
