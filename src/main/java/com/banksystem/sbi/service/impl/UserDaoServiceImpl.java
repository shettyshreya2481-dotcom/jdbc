package com.banksystem.sbi.service.impl;

import com.banksystem.sbi.dao.UserDao;
import com.banksystem.sbi.dao.impl.UserDaoImpl;
import com.banksystem.sbi.dto.UserDto;
import com.banksystem.sbi.service.UserDaoService;

import java.util.Collections;
import java.util.List;

public class UserDaoServiceImpl implements UserDaoService {
UserDao user=new UserDaoImpl ();

    @Override
    public boolean saveData(UserDto userDto) {
        System.out.println ("Data Invoked From Service......" );
        boolean isAdded=false;
        boolean isUserName=false;
        boolean isPhoneNumber=false;
        boolean isAccountNumberValid=false;
        boolean isBranchValid=false;
        boolean isIfscCodeValid=false;

        if(userDto.getUserName ()!=null && !userDto.getUserName ().isEmpty ()){
            isUserName=true;
        }
        if(userDto.getPhoneNumber ()!=null && !userDto.getPhoneNumber ().isEmpty ()){
            isPhoneNumber=true;
        }
        if(userDto.getAccountNumber ()>0){
            isAccountNumberValid=true;
        }
        if(userDto.getIfscCode ()>0){
            isIfscCodeValid=true;
        }
        if(userDto.getBranch ()!=null  && !userDto.getBranch ().isEmpty ()){
            isBranchValid=true;
        }
        if(isBranchValid && isAccountNumberValid && isPhoneNumber && isUserName && isIfscCodeValid){
            user.saveData (userDto);
            isAdded=true;
        }
        return isAdded;
    }

    @Override
    public List<UserDto> getUserName() {
        System.out.println ("Get Data Service Invoked...." );
        return user.getUserName ();
    }

    @Override
    public List<UserDto> getUserIfsc(int ifsc) {
        return user.getUserIfsc ( ifsc );
    }

    @Override
    public List<UserDto> getUserBranchAndAcc(String branch, long acc) {
        return user.getUserBranchAndAcc ( branch,acc );
    }

    @Override
    public boolean editUserBranch(int ifsc,String branch){
         return user.editUserBranch ( ifsc,branch );
    }

    @Override
    public boolean deleteUserByBranch(String branch) {
        return user.deleteUserByBranch ( branch );
    }

}
