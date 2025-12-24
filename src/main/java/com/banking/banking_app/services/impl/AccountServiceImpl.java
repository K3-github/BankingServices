package com.banking.banking_app.services.impl;

import com.banking.banking_app.dto.AccountDto;
import com.banking.banking_app.entities.Account;
import com.banking.banking_app.mapper.AccountMapper;
import com.banking.banking_app.repositories.AccountRepository;
import com.banking.banking_app.services.AccountService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account account= AccountMapper.mapToAccount(accountDto);
        Account savedAccount=accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto getAccountById(Long id) {
        Account account=accountRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Account does not exist"));
        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public AccountDto depositMoney(Long id, double amount) {
        Account account=accountRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Account does not exist"));

        double totalBalance=account.getBalance() + amount;
        account.setBalance(totalBalance);
        Account savedAccount=accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto withdrawMoney(Long id, double amount) {
        Account account=accountRepository
                .findById(id)
                .orElseThrow(()-> new RuntimeException("Account does not exist"));
        double currentBalance=account.getBalance();
        if(currentBalance<amount){
            throw new RuntimeException("Money is not sufficient to be withdrawn");
        }
        double finalBalance=currentBalance-amount;
        account.setBalance(finalBalance);
        Account savedAccount=accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public List<AccountDto> getAllAccounts() {
        List<Account> accountList=accountRepository.findAll();
//        List<AccountDto> accountDtoList = new ArrayList<>();
//        for(Account account: accountList){
//            AccountDto accountDto=AccountMapper.mapToAccountDto(account);
//            accountDtoList.add(accountDto);
//        }
        return accountList.stream()
                .map(AccountMapper::mapToAccountDto)
                .collect(Collectors.toList());
//        return accountDtoList;
    }

    @Override
    public void deleteAccount(Long id) {
        Account account=accountRepository
                .findById(id)
                .orElseThrow(()-> new RuntimeException("Account does not exist"));
        accountRepository.deleteById(id);
    }
}
