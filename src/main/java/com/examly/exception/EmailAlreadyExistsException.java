package main.java.com.examly.exception;

public class EmailAlreadyExistsException extends Exception{
    public EmailAlreadyExistsException(String msg){
        super(msg);
    }
    
}