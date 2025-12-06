package main.java.com.examly.service;

import java.util.*;
import java.sql.*;
import main.java.com.examly.entity.*;
import main.java.com.examly.util.DBConnectionUtil;

public class OrderServiceImpl implements OrderService{
    @Override
    public boolean placeOrder(int cusid,int bookId,int quantity){  //customerid,bookid,requiredquantity will come
        try(Connection con=DBConnectionUtil.getConnection()){
            String sql="SELECT price,quantity FROM books WHERE bookId=?";  //get stock and price of book
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1,bookId);
            ResultSet rs=ps.executeQuery();
            //Book not found
            if(!rs.next()){
                System.out.println("Book not found");
                return false;
            }
            double price=rs.getDouble("price");
            int stock=rs.getInt("quantity");

            //
            if(quantity>stock){
                 System.out.println("Insufficient quantity");
                return false;
            }
            double totamt=price*quantity; //calc totamt
            String isql="INSERT INTO orders(customerId,totalamt) VALUES(?,?)";  //insert into order table

            PreparedStatement ps1=con.prepareStatement(isql,Statement.RETURN_GENERATED_KEYS);
            ps1.setInt(1,cusid);
            ps1.setDouble(2,totamt);
            
            ps1.executeUpdate();
            ResultSet rs1=ps1.getGeneratedKeys();  
            rs1.next();
            int orderId=rs1.getInt(1);

            String sql2="INSERT INTO orderitems(orderId,bookId,quantity,priceatp) VALUES(?,?,?,?)";

            PreparedStatement ps2 =con.prepareStatement(sql2);
            ps2.setInt(1,orderId);
            ps2.setInt(2,bookId);
            ps2.setInt(3,quantity);
            ps2.setDouble(4,price);
            ps2.executeUpdate();

            String usql="UPDATE books SET quantity=quantity-? WHERE bookId=?";

            PreparedStatement ps3=con.prepareStatement(usql);
            ps3.setInt(1,quantity);
            ps3.setInt(2,bookId);
            ps3.executeUpdate();

            return true;         
        }
        catch(SQLException e){
            e.printStackTrace();
            return false;
        }
    }
    @Override
    public List<Order> getOrderByCustomer(int customerId){
        String sql="SELECT * FROM orders WHERE customerId=?";
        List<Order> list=new ArrayList<>();
        try(Connection con=DBConnectionUtil.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){
            ps.setInt(1,customerId);
            ResultSet rs=ps.executeQuery();

            while(rs.next()){
                Order order=new Order(
                    rs.getInt("orderId"),
                    rs.getInt("customerId"),
                    rs.getDouble("totalamt"),
                    rs.getDate("orderDate"));
                    list.add(order);
            }

        }
        catch(SQLException e){
            e.printStackTrace();
            
        }
        return list;
    }
    @Override
    public Order getOrderById(int orderId){
        String sql="SELECT * FROM orders WHERE orderId=?";

        try(Connection con=DBConnectionUtil.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){
            ps.setInt(1,orderId);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                return new Order(
                    rs.getInt("orderId"),
                    rs.getInt("customerId"),
                    rs.getDouble("totalamt"),
                    rs.getDate("orderDate")
                );
            }
        }
        catch(SQLException e){
            e.printStackTrace();

        }
        return null;
    }

}