package com.example.virtual.controller;

import com.example.virtual.model.Rarity;
import com.example.virtual.service.RarityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


@RequestMapping("/rarities")
@Controller
@RequiredArgsConstructor
public class RarityCotroller {
    private final RarityService rarityService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("rarities", rarityService.getAll());
        return "rarity/list";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("rarity", new Rarity());
        return "rarity/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("rarity") Rarity rarity, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("rarity", rarity);
            return "rarity/form";
        }
        rarityService.save(rarity);
        return "redirect:/rarities";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        rarityService.delete(id);
        return "redirect:/rarities";
    }
}
