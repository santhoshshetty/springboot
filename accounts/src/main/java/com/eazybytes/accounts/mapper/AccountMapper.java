package com.eazybytes.accounts.mapper;

import com.eazybytes.accounts.dto.AccountsDto;
import com.eazybytes.accounts.entity.Accounts;

public class AccountMapper {

    public static AccountsDto mapToAccountsDto(AccountsDto accountsDto, Accounts account){
        accountsDto.setAccountNumber(account.getAccountNumber());
        accountsDto.setBranchAddress(account.getBranchAddress());
        accountsDto.setAccountType(account.getAccountType());
        return accountsDto;
    }
    public static Accounts mapToAccount(Accounts account, AccountsDto accountsDto){
        account.setAccountNumber(accountsDto.getAccountNumber());
        account.setAccountType(accountsDto.getAccountType());
        account.setBranchAddress(accountsDto.getBranchAddress());
        return account;
    }
}
