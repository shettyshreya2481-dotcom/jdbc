package com.banksystem.sbi.service;

import com.banksystem.sbi.dto.UserDto;

import java.util.List;

public interface UserDaoService {
    public boolean saveData(UserDto userDto);
    public List<UserDto> getUserName();
    public List<UserDto> getUserIfsc(int ifsc);
    public List<UserDto> getUserBranchAndAcc(String branch,long acc);
    public boolean editUserBranch(int ifsc,String branch);
    public boolean deleteUserByBranch(String branch);
}
