package com.pharmacy.dao;

import com.pharmacy.model.Supplier;
import com.pharmacy.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class SupplierDAO {

    public void addSupplier(Supplier s){

        try(Connection con = DBConnection.getConnection()){

            String sql="INSERT INTO suppliers(name,phone) VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,s.getName());
            ps.setString(2,s.getPhone());

            ps.executeUpdate();

            System.out.println("Supplier Added");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}