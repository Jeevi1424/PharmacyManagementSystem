package com.pharmacy.model;

public class Medicine {

    private int id;
    private String name;
    private double price;
    private int quantity;
    private int supplierId;

    public Medicine(){}

    public Medicine(String name,double price,int quantity,int supplierId){
        this.name=name;
        this.price=price;
        this.quantity=quantity;
        this.supplierId=supplierId;
    }

    public int getId(){ return id; }
    public void setId(int id){ this.id=id; }

    public String getName(){ return name; }
    public void setName(String name){ this.name=name; }

    public double getPrice(){ return price; }
    public void setPrice(double price){ this.price=price; }

    public int getQuantity(){ return quantity; }
    public void setQuantity(int quantity){ this.quantity=quantity; }

    public int getSupplierId(){ return supplierId; }
    public void setSupplierId(int supplierId){ this.supplierId=supplierId; }
}