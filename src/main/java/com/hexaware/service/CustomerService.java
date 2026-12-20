package com.hexaware.service;

import com.hexaware.model.Customer;
import java.sql.SQLException;
import java.util.List;

public interface CustomerService {

    void addCustomer(Customer customer) throws SQLException;

    Customer getCustomerById(int customerId) throws SQLException;

    List<Customer> getAllCustomers() throws SQLException;
}