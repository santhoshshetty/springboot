package com.eazybytes.accounts.service.impl;

import com.eazybytes.accounts.Constants.AccountsConstants;
import com.eazybytes.accounts.dto.AccountsDto;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.entity.Accounts;
import com.eazybytes.accounts.entity.Customer;
import com.eazybytes.accounts.exception.CustomerAlreadyExistsException;
import com.eazybytes.accounts.exception.ResourceNotFoundException;
import com.eazybytes.accounts.mapper.AccountMapper;
import com.eazybytes.accounts.mapper.CustomerMapper;
import com.eazybytes.accounts.repository.AccountRepository;
import com.eazybytes.accounts.repository.CustomerRepository;
import com.eazybytes.accounts.service.IAccountService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements IAccountService {

    private AccountRepository accountRepository;
    private CustomerRepository customerRepository;

    public void createAccount(CustomerDto customerDto) {
        Optional<Customer> customerExists=customerRepository.findByMobileNumber(customerDto.getMobileNumber());
        if(customerExists.isPresent())
            throw new CustomerAlreadyExistsException("Customer Already Registered With Mobile Number: "+customerDto.getMobileNumber());
        Customer customer= CustomerMapper.mapToCustomer(customerDto,new Customer());
        Customer savedCustomer=customerRepository.save(customer);
        Accounts account=createAccount(savedCustomer);
        accountRepository.save(account);
    }

    private Accounts createAccount(Customer customer){
        Accounts account=new Accounts();
        long accountNumber=1000000000L + new Random().nextInt(900000000);
        account.setAccountNumber(accountNumber);
        account.setCustomerId(customer.getCustomerId());
        account.setAccountType(AccountsConstants.SAVINGS);
        account.setBranchAddress(AccountsConstants.ADDRESS);
        return account;
    }

    public CustomerDto fetchAccount(String mobileNumber){
        Customer customer=customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()->new ResourceNotFoundException("Customer Not Found","Mobile Number",mobileNumber)
        );
        Accounts account=accountRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
                ()->new ResourceNotFoundException("Account Not Found","Customer Id",customer.getCustomerId().toString()));
        AccountsDto accountsDto= AccountMapper.mapToAccountsDto(new AccountsDto(),account);
        CustomerDto customerDto=CustomerMapper.mapToCustomerDto(customer,new CustomerDto());
        customerDto.setAccountsDto(accountsDto);
        return customerDto;
    }

    public boolean updateAccount(CustomerDto customerDto){
        boolean isUpdated=false;
        AccountsDto accountsDto=customerDto.getAccountsDto();
        if(null!=accountsDto) {
            Accounts accounts = accountRepository.findById(accountsDto.getAccountNumber()).orElseThrow(
                    () -> new ResourceNotFoundException("Account not found", "Account Number", accountsDto.getAccountNumber().toString()));
            accountRepository.save(accounts);
            Customer customer = customerRepository.findByMobileNumber(customerDto.getMobileNumber()).orElseThrow(
                    () -> new ResourceNotFoundException("Customer not found", "Mobile Number", customerDto.getMobileNumber())
            );
            CustomerMapper.mapToCustomer(customerDto, customer);
            customerRepository.save(customer);
            isUpdated = true;
        }
        return isUpdated;
    }

    @Override
    public boolean deleteAccount(String mobileNumber){
        Customer customer=customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()->new ResourceNotFoundException("Customer Not Found","Mobile Number",mobileNumber)
        );
        accountRepository.deleteByCustomerId(customer.getCustomerId());
        customerRepository.deleteById(customer.getCustomerId());
        return true;
    }
}
