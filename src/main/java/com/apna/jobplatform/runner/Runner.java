package com.apna.jobplatform.runner;

import com.apna.jobplatform.constant.Gender;
import com.apna.jobplatform.controller.AdminController;
import com.apna.jobplatform.dto.UserDto;

import java.util.List;

public class Runner {
    public static void main(String[] args){
        AdminController admin=new AdminController();
        UserDto userDto=new UserDto ();

        userDto.setUserName ("Shreya");
        userDto.setAge (21);
        userDto.setAddress ("Mangaluru");
        userDto.setPhoneNumber ("9740245841");

        UserDto userDto1=new UserDto ();
        userDto1.setUserName ("Meghana");
        userDto1.setAge (21);
        userDto1.setAddress ("Davangere");
        userDto1.setPhoneNumber ("9740245840");

        UserDto userDto2=new UserDto ();
        userDto2.setUserName ("Meghana M j");
        userDto2.setAge (21);
        userDto2.setAddress ("Mysuru");
        userDto2.setPhoneNumber ("9740245848");

        UserDto userDto3=new UserDto ();
        userDto3.setUserName ("Shashikala");
        userDto3.setAge (22);
        userDto3.setAddress ("Davangere");
        userDto3.setPhoneNumber ("9740245847");

        UserDto userDto4 = new UserDto();
        userDto4.setUserName("Ananya S");
        userDto4.setAge(23);
        userDto4.setAddress("Bengaluru");
        userDto4.setPhoneNumber("9740245846");

        UserDto userDto5 = new UserDto();
        userDto5.setUserName("Rohith Kumar");
        userDto5.setAge(24);
        userDto5.setAddress("Mangaluru");
        userDto5.setPhoneNumber("9740245845");

        UserDto userDto6 = new UserDto();
        userDto6.setUserName("Pooja R");
        userDto6.setAge(20);
        userDto6.setAddress("Hubballi");
        userDto6.setPhoneNumber("9740245844");

        UserDto userDto7 = new UserDto();
        userDto7.setUserName("Kiran Shetty");
        userDto7.setAge(25);
        userDto7.setAddress("Udupi");
        userDto7.setPhoneNumber("9740245843");

        UserDto userDto8 = new UserDto();
        userDto8.setUserName("Sneha Patil");
        userDto8.setAge(22);
        userDto8.setAddress("Belagavi");
        userDto8.setPhoneNumber("9740245842");

        UserDto userDto9 = new UserDto();
        userDto9.setUserName("Naveen B");
        userDto9.setAge(21);
        userDto9.setAddress("Shivamogga");
        userDto9.setPhoneNumber("9740245841");

        UserDto userDto10 = new UserDto();
        userDto10.setUserName("Priyanka H");
        userDto10.setAge(23);
        userDto10.setAddress("Tumakuru");
        userDto10.setPhoneNumber("9740245840");

        UserDto userDto11 = new UserDto();
        userDto11.setUserName("Akash Gowda");
        userDto11.setAge(24);
        userDto11.setAddress("Hassan");
        userDto11.setPhoneNumber("9740245839");

        UserDto userDto12 = new UserDto();
        userDto12.setUserName("Divya N");
        userDto12.setAge(22);
        userDto12.setAddress("Ballari");
        userDto12.setPhoneNumber("9740245838");

        UserDto userDto13 = new UserDto();
        userDto13.setUserName("Manoj Kumar");
        userDto13.setAge(26);
        userDto13.setAddress("Raichur");
        userDto13.setPhoneNumber("9740245837");

        UserDto userDto14 = new UserDto();
        userDto14.setUserName("Bhavana K");
        userDto14.setAge(20);
        userDto14.setAddress("Chikkamagaluru");
        userDto14.setPhoneNumber("9740245836");

        UserDto userDto15 = new UserDto();
        userDto15.setUserName("Harish M");
        userDto15.setAge(27);
        userDto15.setAddress("Vijayapura");
        userDto15.setPhoneNumber("9740245835");



        UserDto users[]={ userDto,userDto1,userDto2,userDto3,
                userDto4,userDto5,userDto6,userDto7,userDto8,userDto9,userDto10,
                userDto11,userDto12,userDto13,userDto14,userDto15};


        for(UserDto user:users) {

            String genderinfo = "female";
            Gender gender = Gender.valueOf (genderinfo.toUpperCase ());
            user.setGender (gender);

            admin.saveData (user);
        }
        List list=admin.getData ();
        System.out.println (list);




    }
}
