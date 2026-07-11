package com.banksystem.sbi.controller;

import com.banksystem.sbi.dto.UserDto;
import com.banksystem.sbi.service.UserDaoService;
import com.banksystem.sbi.service.impl.UserDaoServiceImpl;

import java.util.List;

public class UserController {

    UserDaoService userDaoService=new UserDaoServiceImpl ();
    public boolean saveData(UserDto userDto){
        System.out.println ("Data Invoked From Controller...." );
        return  userDaoService.saveData ( userDto );
    }
    public List<UserDto>getUserName() {
        System.out.println ("Get Controller Invoked....." );
        return  userDaoService.getUserName ( );
    }

    public List<UserDto> getUserIfsc(int ifsc)
    {
       return userDaoService.getUserIfsc ( ifsc );
    }
    public List<UserDto> getUserBranchAndAcc(String branch,long acc){
        return userDaoService.getUserBranchAndAcc ( branch,acc );
    }
    public boolean editBranchName(int ifsc,String branch){
        return  userDaoService.editUserBranch ( ifsc,branch );
    }
    public boolean deleteUserByBranch(String branch){
        return userDaoService.deleteUserByBranch ( branch );

    }
}
