package com.skyllx.firstwebapplication.service;

import org.springframework.stereotype.Service;

@Service
public class AuthenticateService {

    public  boolean authenticate(String username,String password){

       boolean usernameResult= username.equalsIgnoreCase("mouni");
       boolean passwordResult= password.equalsIgnoreCase("mounika");

       return usernameResult & passwordResult;



    }
}
