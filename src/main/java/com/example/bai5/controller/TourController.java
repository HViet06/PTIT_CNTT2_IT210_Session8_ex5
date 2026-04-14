package com.example.bai5.controller;

import com.example.bai5.dto.TourDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tour")
public class TourController {

    @GetMapping("/create")
    public String form(Model model) {
        model.addAttribute("tour", new TourDto());
        return "create-tour";
    }

    @PostMapping("/create")
    public String create(
            @Valid @ModelAttribute("tour") TourDto dto,
            BindingResult result) {

        if (result.hasErrors()) {
            return "create-tour";
        }

        return "redirect:/tour/success";
    }
}