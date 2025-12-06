package main.java.com.examly.entity;
import java.util.Date;

public class Order{

    private int orderId;
    private int customerId;
    private double totalamt;
    private Date orderDate;

    public Order(){}
    public Order(int orderId,int customerId,double totalamt,Date orderDate){
        this.orderId=orderId;
        this.customerId=customerId;
        this.totalamt=totalamt;
        this.orderDate=orderDate;
    }

    public Order(int customerId,double totalamt,Date orderDate){
        
        this.customerId=customerId;
        this.totalamt=totalamt;
        this.orderDate=orderDate;
    }
    public Order(int customerId,double totalamt){
        
        this.customerId=customerId;
        this.totalamt=totalamt;
       
    }

    public int getOrderId(){
        return orderId;
    }
    public void setOrderId(int orderId){
        this.orderId=orderId;
    }
    public int getCustomerId(){
        return customerId;
    }
    public void setCustomerId(int customerId){
        this.customerId=customerId;
    }
   
    public double getTotalamt(){
        return totalamt;
    }
    public void setTotalamt(double totalamt){
        this.totalamt=totalamt;
    }

    public Date getOrderDate(){
        return orderDate;
    }   
    public void setOrderDate(Date orderDate){
        this.orderDate=orderDate;
    }
    @Override
    public String toString(){
        return orderId+" "+customerId+" "+totalamt+" "+orderDate;
    }

}