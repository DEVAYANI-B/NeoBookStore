package main.java.com.examly.entity;

public class OrderItem{
    private int itemId;
    private int orderId;
    private int bookId;
    private int quantity;
    private double priceatp;

    public OrderItem(){}
    public OrderItem(int itemId,int orderId,int bookId,int quantity,double priceatp){
        this.itemId=itemId;
        this.orderId=orderId;
        this.bookId=bookId;
        this.quantity=quantity;
        this.priceatp=priceatp;
    }
    public int getItemId(){
        return itemId;
    }
    public void setItemId(int itemId){
        this.itemId=itemId;
    }
    public int getOrderId(){
        return orderId;
    }
    public void setOrderId(int orderId){
        this.orderId=orderId;
    }
    public int getBookId(){
        return bookId;
    }
    public void setBookId(int bookId){
        this.bookId=bookId;
    }
    public int getQuantity(){
        return quantity;
    }
    public void setQuantity(int quantity){
        this.quantity=quantity;
    }
    public double getPriceatp(){
        return priceatp;
    }
    public void setPriceatp(double priceatp){
        this.priceatp=priceatp;
    }
    @Override
    public String toString(){
        return itemId+" "+orderId+" "+bookId+" "+quantity+" "+priceatp;
    }
    






     
}