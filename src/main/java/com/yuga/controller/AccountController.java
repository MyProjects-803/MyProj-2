package com.yuga.controller;

import com.yuga.request.AccountRequestDto;
import com.yuga.response.AccountResponseDto;
import com.yuga.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService service;

    @PostMapping("/save")
    public ResponseEntity<AccountResponseDto> saveAccountsInfo(@RequestBody AccountRequestDto dto){
        AccountResponseDto responseDto = service.saveAccountInfo(dto);
        return ResponseEntity.status(HttpStatus.OK).body(responseDto);
    }

}
