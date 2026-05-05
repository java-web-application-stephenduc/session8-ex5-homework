package com.re.ex.controller;

import com.re.ex.dto.TourDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/tours")
public class TourController {

    @GetMapping("/create")
    public String showForm(Model model) {
        model.addAttribute("tourDto", new TourDto());
        return "ex5/create-tour";
    }

    @PostMapping("/create")
    public String saveTour(@Valid @ModelAttribute("tourDto") TourDto tourDto,
                           BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "ex5/create-tour";
        }
        return "redirect:/tours/success";
    }
}
