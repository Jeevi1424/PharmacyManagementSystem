package com.pharmacy;

import com.pharmacy.service.PharmacyService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        PharmacyService service = new PharmacyService();
        Scanner sc = new Scanner(System.in);

        while(true){

            System.out.println("\n--- Pharmacy Management ---");
            System.out.println("1 Add Supplier");
            System.out.println("2 Add Medicine");
            System.out.println("3 View Medicines");
            System.out.println("4 Sell Medicine");
            System.out.println("5 Exit");

            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    System.out.print("Supplier Name:");
                    String sname=sc.next();
                    System.out.print("Phone:");
                    String phone=sc.next();

                    service.addSupplier(sname,phone);
                    break;

                case 2:
                    System.out.print("Medicine Name:");
                    String mname=sc.next();
                    System.out.print("Price:");
                    double price=sc.nextDouble();
                    System.out.print("Quantity:");
                    int qty=sc.nextInt();
                    System.out.print("Supplier ID:");
                    int sid=sc.nextInt();

                    service.addMedicine(mname,price,qty,sid);
                    break;

                case 3:
                    service.viewMedicines();
                    break;

                case 4:
                    System.out.print("Medicine ID:");
                    int mid=sc.nextInt();
                    System.out.print("Quantity:");
                    int q=sc.nextInt();
                    System.out.print("Total Price:");
                    double total=sc.nextDouble();

                    service.sellMedicine(mid,q,total);
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}