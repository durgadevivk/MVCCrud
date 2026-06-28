package com.oranium.MVCCrud.controller;

import com.oranium.MVCCrud.model.Student;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class StudentController{

@Value("${countries}")
    private List<String>  country;

    @GetMapping("/studentForm")
    public String studentForm(Model model){
        Student st = new Student();
        model.addAttribute("student",st);
        model.addAttribute("country",country);

        return "student-form";
    }
    @PostMapping("/processStudentForm")
    public String processStudentForm(@ModelAttribute("student")Student st){
        System.out.println(st.getFirstName()+" "+st.getLasName()+" "+st.getCountry()+" "+st.getFavLang()+" "+st.getLanguage());
        return "student-confirmation";
    }



}
