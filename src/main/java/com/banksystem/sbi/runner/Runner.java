package com.banksystem.sbi.runner;

import com.banksystem.sbi.controller.UserController;
import com.banksystem.sbi.dto.UserDto;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Runner {
    public static void main(String[] args) {
        Scanner sc = new Scanner ( System.in );
        UserDto userDto1 = new UserDto ( );
        UserController userController = new UserController ( );
        List<UserDto> info = new ArrayList<> ( );

        String yesOrNo = null;
        do {
            System.out.println ( "Press 1 to Save Data" );
            System.out.println ( "Press 2 to getData" );
            System.out.println ( "Press 3 to Update Data" );
            System.out.println ( "Press 4 to Delete Data" );

            System.out.println ( "Enter the Option" );
            int option = sc.nextInt ( );

            switch (option) {

                case 1:

                        UserDto userDto = new UserDto ( );
                        System.out.println ( "Enter the UserName" );
                        sc.nextLine ();
                        String user = sc.nextLine ( );
                        userDto.setUserName ( user );

                        System.out.println ( "Enter the PhoneNumber" );
                        String phone = sc.next ( );
                        userDto.setPhoneNumber ( phone );

                        System.out.println ( "Enter the AccountNumber" );
                        long accNo = sc.nextLong ( );
                        userDto.setAccountNumber ( accNo );

                        System.out.println ( "Enter the Branch" );
                        sc.nextLine ();
                        String branch = sc.nextLine ( );
                        userDto.setBranch ( branch );

                        System.out.println ( "Enter the IFSC Code" );
                        int ifsc = sc.nextInt ( );
                        userDto.setIfscCode ( ifsc );

                    System.out.println ("Data Invoked From Runner" );
                        userController.saveData ( userDto );


                        break;

                        case 2:
                            System.out.println ("Press 1 Get User Name :" );
                            System.out.println ("Press 2 Get UserIfsc Code:" );
                            System.out.println ("Press 3 Get User Branch And Acc" );

                            System.out.println ("Enter your Choice:" );
                            int choice=sc.nextInt ();
                            switch(choice) {
                                case 1:

                                    List name = userController.getUserName ( );
                                    System.out.println ( name );


                                    break;
                                case 2:
                                    System.out.println ( "Enter User IFSC:" );
                                    sc.nextLine ( );
                                    int ifscCode = sc.nextInt ( );
                                    List userifsc = userController.getUserIfsc ( ifscCode );
                                    System.out.println ( userifsc );

                                    break;

                                case 3:
                                    System.out.println ( "Enter Branch and AccNo" );
                                    sc.nextLine ( );
                                    String userbranch = sc.nextLine ( );
                                    long accNumber = sc.nextLong ( );
                                    List userinfo = userController.getUserBranchAndAcc ( userbranch, accNumber );
                                    System.out.println ( userinfo );

                                    break;

                                default:
                                    System.out.println ("Provide Valid Number...." );
                                    break;
                            }

                       case 3:
                           System.out.println ("Existing IFSC  Code:" );
                           int ifscCode= sc.nextInt ( );
                           System.out.println ("Edit Branch Name:" );
                           String branchName=sc.next();
                           boolean branchInfo= userController.editBranchName (ifscCode,branchName );
                           System.out.println (branchInfo );
                           break;

                       case 4:
                           System.out.println ("Enter Existing Branch Name" );
                           String bankBranch= sc.next ( );
                           userController.deleteUserByBranch ( bankBranch );
                           break;


                    }

            System.out.println ("Want to Try Again Type Yes Or No:" );
            yesOrNo=sc.next ();

        } while (yesOrNo.equalsIgnoreCase ( "yes" ));

        sc.close();
    }
}
