package controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api")
public class MyFirstController {

    @GetMapping("/get")
    public String getHtml(){
        return "test";
    }

}
