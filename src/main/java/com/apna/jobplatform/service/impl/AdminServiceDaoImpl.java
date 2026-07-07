package com.apna.jobplatform.service.impl;

import com.apna.jobplatform.dao.AdminDao;
import com.apna.jobplatform.dao.impl.AdminDaoImpl;
import com.apna.jobplatform.dto.UserDto;
import com.apna.jobplatform.service.AdminServiceDao;

import java.util.Collections;
import java.util.List;

public class AdminServiceDaoImpl implements AdminServiceDao {
    AdminDao adminDao=new AdminDaoImpl();
    @Override
    public boolean saveData(UserDto userDto) {
        System.out.println ("Service Dao Invoked...");
        boolean isAdded = false;
        boolean isNameAdded = false;
        boolean isPhoneNumberAdded = false;
        boolean isGenderAdded = false;
        boolean isAddressAdded = false;
        boolean isAgeAdded = false;

        if(userDto.getUserName()!=null  && !userDto.getUserName().isEmpty()
                && userDto.getUserName().matches("^[A-Za-z]+(\\s[A-Za-z]+)*$")){
            isNameAdded=true;
        }
        if(userDto.getPhoneNumber()!=null && userDto.getPhoneNumber().matches("^[6-9][0-9]{9}$")){
            isPhoneNumberAdded=true;
        }
        if(userDto.getAge()>0){
            isAgeAdded=true;
        }
        if(userDto.getAddress()!=null){
            isAddressAdded=true;
        }
        if(userDto.getGender()!=null){
            isGenderAdded=true;
        }
        if(isAddressAdded && isAgeAdded && isGenderAdded && isNameAdded && isPhoneNumberAdded){
            adminDao.saveData(userDto);

            isAdded=true;
        }

        return isAdded;
    }



    @Override
    public List<UserDto> getData() {
        return adminDao.getData ();
    }
}
