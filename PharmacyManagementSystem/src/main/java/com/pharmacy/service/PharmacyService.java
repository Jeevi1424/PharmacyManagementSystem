package com.pharmacy.service;

import com.pharmacy.dao.*;
import com.pharmacy.model.*;

public class PharmacyService {

    MedicineDAO medicineDAO = new MedicineDAO();
    SupplierDAO supplierDAO = new SupplierDAO();
    SaleDAO saleDAO = new SaleDAO();

    public void addMedicine(String name,double price,int qty,int supplierId){

        Medicine m = new Medicine(name,price,qty,supplierId);
        medicineDAO.addMedicine(m);
    }

    public void addSupplier(String name,String phone){

        Supplier s = new Supplier(name,phone);
        supplierDAO.addSupplier(s);
    }

    public void sellMedicine(int id,int qty,double total){

        saleDAO.sellMedicine(id,qty,total);
    }

    public void viewMedicines(){

        medicineDAO.viewMedicines();
    }
}