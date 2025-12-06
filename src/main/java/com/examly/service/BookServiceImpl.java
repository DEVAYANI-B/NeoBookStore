package main.java.com.examly.service;

import java.sql.*;
import java.util.*;
import main.java.com.examly.entity.Book;
import main.java.com.examly.util.DBConnectionUtil;

public class BookServiceImpl implements BookService{

    @Override
    public boolean addBook(Book book){
        String sql="INSERT INTO books(title,author,price,quantity) VALUES(?,?,?,?)";

        try(Connection con=DBConnectionUtil.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){
            
            ps.setString(1,book.getTitle());
            ps.setString(2,book.getAuthor());
            ps.setDouble(3,book.getPrice());
            ps.setInt(4,book.getQuantity());

            return ps.executeUpdate()>0;
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
    @Override
    public List<Book> getAllBooks(){
        String sql="SELECT * FROM books";
        List<Book> list=new ArrayList<>();

        try(Connection con=DBConnectionUtil.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                Book bk=new Book(
                    rs.getInt("bookId"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getDouble("price"),
                    rs.getInt("quantity")
                );
                list.add(bk);
            }
            
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return list;
    }
    @Override
    public boolean updateQuantity(int bookId,int nquantity){
        
        String usql="UPDATE books SET quantity=? WHERE bookId=?";
        try(Connection con=DBConnectionUtil.getConnection();
        PreparedStatement ps=con.prepareStatement(usql)){
            ps.setInt(1,nquantity);
            ps.setInt(2,bookId);

            return ps.executeUpdate()>0;
        }                
        catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
    @Override
    public boolean deleteBook(int bookId){
        String sql="DELETE FROM books WHERE bookId=?";
        try(Connection con=DBConnectionUtil.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){
            ps.setInt(1,bookId);
            return ps.executeUpdate()>0;
        }
        catch(SQLException e){
            e.printStackTrace();

        }
        return false;
    }
    
}
