package br.edu.ifrn.exercise_spring.model;

public class Product {
    private long id;

    private String name;

    private double price;

    private int quantity;

    public Product(long id, String name, double price, int quantity){
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public long getId(){
        return this.id;
    }

    public void setId(long Id){
        if (Id <= 0)
            return;

        this.id = Id;
    }

    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }

    public double getPrice(){
        return this.price;
    }

    public void setPrice(double price){
        this.price = price;
    }

    public int getQuantity(){
        return this.quantity;
    }

    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
}
