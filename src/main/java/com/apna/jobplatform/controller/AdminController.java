package com.apna.jobplatform.controller;

import com.apna.jobplatform.dto.UserDto;
import com.apna.jobplatform.service.AdminServiceDao;
import com.apna.jobplatform.service.impl.AdminServiceDaoImpl;

import java.util.List;

public class AdminController {
AdminServiceDao adminServiceDao=new AdminServiceDaoImpl ();


    public boolean saveData(UserDto userDto){

        System.out.println ("Controller Invoked");
        return adminServiceDao.saveData (userDto);
    }

    public List<UserDto> getData(){
        return adminServiceDao.getData ();
    }
}
