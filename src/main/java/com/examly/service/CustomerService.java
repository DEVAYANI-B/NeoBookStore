package main.java.com.examly.service;

import main.java.com.examly.entity.Customer;
import main.java.com.examly.exception.EmailAlreadyExistsException;

public interface CustomerService{
    boolean emailexists(String email);
    boolean signupCustomer(Customer customer) throws EmailAlreadyExistsException;
    Customer loginCustomer(String email,String password);


}