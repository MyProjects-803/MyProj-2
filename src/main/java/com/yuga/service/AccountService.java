package com.yuga.service;

import com.yuga.request.AccountRequestDto;
import com.yuga.response.AccountResponseDto;

public interface AccountService {
    public AccountResponseDto saveAccountInfo(AccountRequestDto dto);
}
