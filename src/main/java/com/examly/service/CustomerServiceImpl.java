package main.java.com.examly.service;

import java.sql.*;

import main.java.com.examly.entity.Customer;

import main.java.com.examly.exception.*;
import main.java.com.examly.util.DBConnectionUtil;

public class CustomerServiceImpl implements CustomerService{
    @Override 
    public boolean emailexists(String email){
        String sql="SELECT email FROM customers WHERE email=?";

        try(Connection con=DBConnectionUtil.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(1,email);
            ResultSet rs=ps.executeQuery();
            return rs.next();

        }
        catch(SQLException e){
            e.printStackTrace();
            }
            return false;
    }

    @Override
    public boolean signupCustomer(Customer customer) throws EmailAlreadyExistsException{

        if(emailexists(customer.getEmail())){
            throw new EmailAlreadyExistsException("Email already registered");

        }
        String sql="INSERT INTO customers(name,email,password) VALUES(?,?,?)";

        try(Connection con=DBConnectionUtil.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){
            
            ps.setString(1,customer.getName());
            ps.setString(2,customer.getEmail());
            ps.setString(3,customer.getPassword());
            return ps.executeUpdate()>0;

        }
        catch(SQLException e){
            e.printStackTrace();
            return false;
        }        
       
    }
    @Override
    public Customer loginCustomer(String email,String password){
        String sql="SELECT * FROM customers WHERE email=? AND password=?";

        try(Connection con=DBConnectionUtil.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(1,email);
            ps.setString(2,password);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                return new Customer(
                    rs.getInt("customerId"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("password")
                );
                
            }
        }
        catch(SQLException e){
            e.printStackTrace();
            
        }
        return null;
    }


}