package com.yuga.request;

import lombok.Data;

import java.time.Instant;

@Data
public class AccountRequestDto {
    private Long accountId;
    private String firstName;
    private String lastName;
    private Long aadhar;
    private Long phoneNumber;
    private String accountType;
    private String createdBy;
    private String lastUpdatedBy;
    private Character status;
    private Instant createdDate;
    private Instant lastUpdatedDate;
}
