package com.pharmacy.dao;

import com.pharmacy.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class SaleDAO {

    public void sellMedicine(int medicineId,int quantity,double totalPrice){

        try(Connection con = DBConnection.getConnection()){

            String saleSql="INSERT INTO sales(medicine_id,quantity,total_price) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(saleSql);

            ps.setInt(1,medicineId);
            ps.setInt(2,quantity);
            ps.setDouble(3,totalPrice);

            ps.executeUpdate();

            String updateStock="UPDATE medicines SET quantity=quantity-? WHERE medicine_id=?";

            PreparedStatement ps2 = con.prepareStatement(updateStock);

            ps2.setInt(1,quantity);
            ps2.setInt(2,medicineId);

            ps2.executeUpdate();

            System.out.println("Sale Completed");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}