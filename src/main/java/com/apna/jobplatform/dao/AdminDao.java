package com.apna.jobplatform.dao;

import com.apna.jobplatform.dto.UserDto;

import java.util.List;

public interface AdminDao {

    public boolean saveData(UserDto userDto);
    public List<UserDto> getData();
}
