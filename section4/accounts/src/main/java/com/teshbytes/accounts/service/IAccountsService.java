package com.teshbytes.accounts.service;

import com.teshbytes.accounts.dto.CustomerDto;

public interface IAccountsService {

     void createAccount(CustomerDto customerDto);
     CustomerDto fetchCustomer(String mobileNumber);
     boolean updateCustomerAccount(CustomerDto customerDto);
     boolean deleteCustomerAccount(String mobileNumber);
}
