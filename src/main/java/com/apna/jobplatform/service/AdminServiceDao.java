package com.apna.jobplatform.service;

import com.apna.jobplatform.dto.UserDto;

import java.util.List;

public interface AdminServiceDao {
    public boolean saveData(UserDto userDto);
    public List<UserDto> getData();
}
