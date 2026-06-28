package com.oranium.MVCCrud.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;

@Controller
public class MyController {

    @GetMapping("/")
    public String hi(Model model)
    {
        model.addAttribute("message" ,"Hello World");
        return "index";
    }

    @GetMapping("/hi")
    public String hello(Model model){
        long currentTime = System.currentTimeMillis();
        System.out.println(currentTime);
        model.addAttribute("message" , LocalDateTime.now());
        return "index";
    }
@RequestMapping("/showForm")
public String showForm(){
        return "helloworld_form";
}
@RequestMapping("/processForm")
public String processForm()
{
        return "helloworld";
}
@RequestMapping("/processFormTwo")
    public String processFormTwo(HttpServletRequest req , Model model){
        String theName = req.getParameter("studentName");
        theName = theName.toUpperCase();
        String result = "Hello " + theName;
        model.addAttribute("message" , result);
        return "helloworld";
}
@RequestMapping("/processFormThree")
    public String processFormThree(@RequestParam("studentName") String Name, Model model) {
    Name = Name.toUpperCase();
    String result = "Hii" + " " + Name;
    model.addAttribute("Data", result);
    return "helloworld";
}

}
