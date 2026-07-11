package com.banksystem.sbi.dao.impl;

import com.banksystem.sbi.dao.UserDao;
import com.banksystem.sbi.dto.UserDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UserDaoImpl implements UserDao {

    List<UserDto> user=new ArrayList<> ();



    String url="jdbc:mysql://localhost:3306/userinfo_db";
    String userName="root";
    String password="9740245841";
    @Override
    public boolean saveData(UserDto userDto) {
        System.out.println ("Data Stored to JDBC" );
         boolean isAdded=false;
        Connection connection=null;
        try{
            Class.forName ("com.mysql.cj.jdbc.Driver");
            connection= DriverManager.getConnection (url,userName,password);
            Statement statement=connection.createStatement ();
            String sql="insert into user_info values('"+userDto.getUserName ()+ "'," +
                    "'"+userDto.getPhoneNumber ()+"','"+userDto.getAccountNumber ()+"'," +
                    "'"+userDto.getBranch ()+"','"+userDto.getIfscCode ()+"')";
            statement.execute(sql);
            isAdded=true;
           }catch(Exception e){
            System.out.println ( e );
           } finally {
            try {
                if ( connection != null ) {
                    connection.close ( );
                }
            }catch(Exception e){
                System.out.println (e);
            }
        }
        return isAdded;
    }

    @Override
    public List<UserDto> getUserName() {
        System.out.println ("Get UserName From Dao" );

        Connection connection=null;
        try{
            System.out.println ("Entering Try Block " );
            Class.forName ("com.mysql.cj.jdbc.Driver");

            connection= DriverManager.getConnection (url,userName,password);
            String sql="select * from user_info";
            Statement statement=connection.createStatement ();

            ResultSet res=statement.executeQuery (sql);


            while(res.next()){
                UserDto userdto=new UserDto ();
                userdto.setUserName ( res.getString ( "userName" ));
                userdto.setPhoneNumber ( res.getString ( "phoneNumber" ) );
                userdto.setBranch ( res.getString ( "branch" ) );
                userdto.setIfscCode ( res.getInt ( "ifscCode" ) );
                userdto.setAccountNumber ( res.getLong ( "accountNumber" ) );
                user.add(userdto);
            }

        }catch(Exception e){
            System.out.println ( e );
        } finally {
            try {
                if ( connection != null ) {
                    connection.close ( );
                }
            } catch (Exception e) {
                System.out.println ( e );
            }
        }
        return user ;
    }

    @Override
    public List<UserDto> getUserIfsc(int ifsc) {
        System.out.println ("Get Ifsc Code" );
        Connection connection=null;
        try{
            System.out.println ("Entering Try Block " );
            Class.forName ("com.mysql.cj.jdbc.Driver");

            connection= DriverManager.getConnection (url,userName,password);
            String sql="select * from user_info where ifscCode=?";
            PreparedStatement statement=connection.prepareStatement (sql);
            statement.setInt (1,ifsc);
            ResultSet res=statement.executeQuery ();


            while(res.next()){
                UserDto userdto=new UserDto ();
                userdto.setUserName ( res.getString ( "userName" ));
                userdto.setPhoneNumber ( res.getString ( "phoneNumber" ) );
                userdto.setBranch ( res.getString ( "branch" ) );
                userdto.setIfscCode ( res.getInt ( "ifscCode" ) );
                userdto.setAccountNumber ( res.getLong ( "accountNumber" ) );
                user.add(userdto);
            }

        }catch(Exception e){
            System.out.println ( e );
        } finally {
            try {
                if ( connection != null ) {
                    connection.close ( );
                }
            } catch (Exception e) {
                System.out.println ( e );
            }
        }
        return user;
    }

    @Override
    public List<UserDto> getUserBranchAndAcc(String branch, long acc) {
        System.out.println ("Get Branch And IFSC" );
        Connection connection=null;
        try{
            System.out.println ("Entering Try Block " );
            Class.forName ("com.mysql.cj.jdbc.Driver");

            connection= DriverManager.getConnection (url,userName,password);
            String sql="select * from user_info where branch=? and accountNumber=?";
            PreparedStatement statement=connection.prepareStatement (sql);
            statement.setString (1,branch);
            statement.setLong ( 2,acc );
            ResultSet res=statement.executeQuery ();


            while(res.next()){
                UserDto userdto=new UserDto ();
                userdto.setUserName ( res.getString ( "userName" ));
                userdto.setPhoneNumber ( res.getString ( "phoneNumber" ) );
                userdto.setBranch ( res.getString ( "branch" ) );
                userdto.setIfscCode ( res.getInt ( "ifscCode" ) );
                userdto.setAccountNumber ( res.getLong ( "accountNumber" ) );
                user.add(userdto);
            }

        }catch(Exception e){
            System.out.println ( e );
        } finally {
            try {
                if ( connection != null ) {
                    connection.close ( );
                }
            } catch (Exception e) {
                System.out.println ( e );
            }
        }
        return user;
    }

    @Override
    public boolean editUserBranch(int ifsc,String branch) {
        boolean isUpdated=false;
        Connection connection=null;
        try{
            System.out.println ("Entering Try Block " );
            Class.forName ("com.mysql.cj.jdbc.Driver");

            connection= DriverManager.getConnection (url,userName,password);
            String sql="update user_info set branch=? where ifscCode=?";
            PreparedStatement statement=connection.prepareStatement (sql);
            statement.setString ( 1,branch );
            statement.setInt (2,ifsc);
            int res=statement.executeUpdate ();


            if(res>0){
                System.out.println ("Updated SuccesFully"+res );
                isUpdated=true;
            }else{
                System.out.println ("No Updates Yet." +res);
            }

        }catch(Exception e){
            System.out.println ( e );
        } finally {
            try {
                if ( connection != null ) {
                    connection.close ( );
                }
            } catch (Exception e) {
                System.out.println ( e );
            }
        }
        return isUpdated;
    }

    @Override
    public boolean deleteUserByBranch(String branch) {
        boolean isDeleted=false;
        Connection connection=null;
        try{
            System.out.println ("Entering Try Block " );
            Class.forName ("com.mysql.cj.jdbc.Driver");
            connection= DriverManager.getConnection (url,userName,password);
            String sql="delete from user_info where branch=?";
            PreparedStatement statement=connection.prepareStatement (sql);
            statement.setString ( 1,branch );
            int res=statement.executeUpdate ();
            if(res>0){
                System.out.println ("Delete SuccesFully"+res );
                isDeleted=true;
            }else{
                System.out.println ("No Delete Yet." +res);
            }
        }catch(Exception e){
            System.out.println ( e );
        } finally {
            try {
                if ( connection != null ) {
                    connection.close ( );
                }
            } catch (Exception e) {
                System.out.println ( e );
            }
        }
        return isDeleted;
    }
}
