package co.Nitish.user_security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HomeController {

     @GetMapping
    public String home(){
         return "welcome in Home";
    }
     @GetMapping("/admin")
      public String admin(){
         return " Hello Admin ";
     }

     @GetMapping("/user")
    public String userHome(){
        return  "Welcome user";
     }

}
