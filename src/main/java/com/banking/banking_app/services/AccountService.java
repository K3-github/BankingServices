package com.banking.banking_app.services;

import com.banking.banking_app.dto.AccountDto;

import java.util.List;

public interface AccountService {

    AccountDto createAccount(AccountDto accountDto);

    AccountDto getAccountById(Long id);

    AccountDto depositMoney(Long id,double amount);

    AccountDto withdrawMoney(Long id,double amount);

    List<AccountDto> getAllAccounts();

    void deleteAccount(Long id);
}
