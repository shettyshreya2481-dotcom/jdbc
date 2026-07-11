package com.banksystem.sbi.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor

public class UserDto {
    private String userName;
    private String phoneNumber;
    private long accountNumber;
    private String branch;
    private int ifscCode;
}
