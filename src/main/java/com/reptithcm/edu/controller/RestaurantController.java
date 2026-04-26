package com.reptithcm.edu.controller;

import com.reptithcm.edu.model.RestaurantProfile;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/session07")
public class RestaurantController {

    @GetMapping("/merchant/form")
    public String getFormPost(@ModelAttribute("profile") RestaurantProfile profile){
        return "form";
    }

    @PostMapping("/merchant/update-profile")
    public String updateProfile(RestaurantProfile profile){
        System.out.println("ten quan: " + profile.getName());
        // goi service luu database
        return "success";
    }
}
