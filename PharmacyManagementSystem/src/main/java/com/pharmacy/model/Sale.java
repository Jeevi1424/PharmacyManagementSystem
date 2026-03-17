package com.pharmacy.model;

public class Sale {

    private int medicineId;
    private int quantity;
    private double totalPrice;

    public Sale(){}

    public Sale(int medicineId,int quantity,double totalPrice){
        this.medicineId=medicineId;
        this.quantity=quantity;
        this.totalPrice=totalPrice;
    }

    public int getMedicineId(){ return medicineId; }
    public void setMedicineId(int medicineId){ this.medicineId=medicineId; }

    public int getQuantity(){ return quantity; }
    public void setQuantity(int quantity){ this.quantity=quantity; }

    public double getTotalPrice(){ return totalPrice; }
    public void setTotalPrice(double totalPrice){ this.totalPrice=totalPrice; }
}