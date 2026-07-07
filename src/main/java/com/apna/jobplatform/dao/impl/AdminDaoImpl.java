package com.apna.jobplatform.dao.impl;

import com.apna.jobplatform.constant.Gender;
import com.apna.jobplatform.dao.AdminDao;
import com.apna.jobplatform.dto.UserDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AdminDaoImpl implements AdminDao {

    String url="jdbc:mysql://localhost:3306/apna_db";
    String userName="root";
    String password="9740245841";

    @Override
    public boolean saveData(UserDto userDto) {
        System.out.println ("Dao Invoked .....");
        boolean isSaved=false;
        Connection connection=null;

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection= DriverManager.getConnection(url,userName,password);

            String sql="insert into  apnainfo_db values('"+userDto.getUserName()+"'," +
                    "'"+userDto.getPhoneNumber()+"','"+userDto.getAddress ()+"'," +
                    "'"+userDto.getGender()+"','"+userDto.getAge()+"') ";

            Statement statement=connection.createStatement();
            statement.execute(sql);
            isSaved=true;


        } catch (Exception e) {
            System.out.println (e);
        } finally {
            try {
                connection.close ();
            } catch (SQLException e) {
                throw new RuntimeException (e);
            }
        }
        return isSaved;
    }

    @Override
    public List<UserDto> getData() {
        System.out.println ("Dao Invoked .....");
        Connection connection=null;

        List<UserDto> list=new ArrayList<> ();

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection= DriverManager.getConnection(url,userName,password);

          String sql="select * from apnainfo_db";
            Statement statement=connection.createStatement();


            ResultSet rs=  statement.executeQuery(sql);

            while(rs.next()) {
                UserDto userDto=new UserDto ();
                userDto.setUserName (rs.getString ("userName"));
                userDto.setPhoneNumber (rs.getString ("phoneNumber"));
                userDto.setAddress (rs.getString ("address"));

                String genderInfo = rs.getString ("gender");
                Gender gender = Gender.valueOf (genderInfo.toUpperCase ());
                userDto.setGender (gender);

                userDto.setAge (rs.getInt ("age"));

                list.add(userDto);

            }

        } catch (Exception e) {
            System.out.println (e);
        } finally {
            try {
                if(connection!=null)
                connection.close ();
            } catch (SQLException e) {
                throw new RuntimeException (e);
            }
        }
        return list;
    }
}
