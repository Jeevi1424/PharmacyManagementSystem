package com.pharmacy.dao;

import com.pharmacy.model.Medicine;
import com.pharmacy.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MedicineDAO {

    public void addMedicine(Medicine m){

        try(Connection con = DBConnection.getConnection()){

            String sql="INSERT INTO medicines(name,price,quantity,supplier_id) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,m.getName());
            ps.setDouble(2,m.getPrice());
            ps.setInt(3,m.getQuantity());
            ps.setInt(4,m.getSupplierId());

            ps.executeUpdate();

            System.out.println("Medicine Added");

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void viewMedicines(){

        try(Connection con = DBConnection.getConnection()){

            String sql="SELECT * FROM medicines";
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                System.out.println(
                        rs.getInt("medicine_id")+" "+
                        rs.getString("name")+" "+
                        rs.getDouble("price")+" "+
                        rs.getInt("quantity")
                );
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}