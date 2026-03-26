package com.swamy.SprigBootWeb;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController
{
    @RequestMapping("/")
    public String home()
    {
        System.out.println("hey");
        return "index.jsp";
    }

    @RequestMapping("/add")
    public String add(int num1, int num2, Model model)
    {
        int res= num1+num2;
        model.addAttribute("res", res);
        return "result.jsp";
    }
}
