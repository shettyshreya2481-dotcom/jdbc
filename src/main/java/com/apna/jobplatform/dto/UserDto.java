package com.apna.jobplatform.dto;

import com.apna.jobplatform.constant.Gender;
import lombok.Data;

@Data

public class UserDto {
    private String userName;
    private String phoneNumber;
    private String address;
    private Gender gender;;
    private int age;
}
