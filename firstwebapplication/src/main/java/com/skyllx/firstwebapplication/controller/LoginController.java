package com.skyllx.firstwebapplication.controller;

import com.skyllx.firstwebapplication.service.AuthenticateService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

//http://localhost:8080/login
@Controller
@SessionAttributes(names="username")
public class LoginController {

    private static final Logger logger=LoggerFactory.getLogger(LoginController.class);

//    @RequestMapping("/login")
//    //http://localhost:8080/login?name=mouni for printing the name in the browser with the message
//    public String login(@RequestParam String name, ModelMap mapper)
//    {
//        logger.info("Request reached the method");
//        //System.out.println(name);
//        mapper.put("name",name);
//        logger.debug(name);
//        return "login";
//    }

    @Autowired //compulsory for field injection
    private AuthenticateService authenticateService;
    @RequestMapping(value="/login",method= RequestMethod.GET)
    public String login()
    {
        return "login";
    }

    @RequestMapping(value="/login",method= RequestMethod.POST)
    public String welcome(@RequestParam String username,@RequestParam String password,ModelMap mapper)
    {
        mapper.put("username",username);
        mapper.put("password",password);
        if(authenticateService.authenticate(username, password)){
            return "welcome";
        }
        return "login";
    }
}
