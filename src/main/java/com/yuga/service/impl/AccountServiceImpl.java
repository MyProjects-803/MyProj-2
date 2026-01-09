package com.yuga.service.impl;

import com.yuga.entity.AccountEntity;
import com.yuga.repo.AccountsRepository;
import com.yuga.request.AccountRequestDto;
import com.yuga.response.AccountResponseDto;
import com.yuga.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountsRepository repo;

    @Override
    public AccountResponseDto saveAccountInfo(AccountRequestDto dto){

        AccountEntity entity = new AccountEntity();
        AccountResponseDto responseDto = new AccountResponseDto();
        entity.setAccountId(dto.getAccountId());
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setAadhar(dto.getAadhar());
        entity.setAccountType(dto.getAccountType());
        entity.setPhoneNumber(dto.getPhoneNumber());
        entity.setStatus(dto.getStatus());
        entity.setCreatedBy(dto.getCreatedBy());
        entity.setCreatedDate(dto.getCreatedDate());
        entity.setLastUpdatedBy(dto.getLastUpdatedBy());
        entity.setLastUpdateDate(dto.getLastUpdatedDate());
        repo.save(entity);
        responseDto.setMsg("Account info saved successfully for account id :" +entity.getAccountId());
        return responseDto;
    }
}
