package com.example.virtual.controller;

import com.example.virtual.model.GameItem;
import com.example.virtual.service.GameItemService;
import com.example.virtual.service.RarityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@RequestMapping("/items")
@Controller
@RequiredArgsConstructor
public class GameItemController {
    private final GameItemService gameItemService;
    private final RarityService rarityService;

    @GetMapping()
    public String list(@RequestParam(defaultValue = "") String keyword, @RequestParam(required = false) Long rarityId, @RequestParam(defaultValue = "0") int page, Model model) {
        model.addAttribute("page", page);
        model.addAttribute("keyword", keyword);
        model.addAttribute("rarities", rarityService.getAll());
        model.addAttribute("rarityId", rarityId);
        model.addAttribute("items", gameItemService.getAll(keyword, rarityId, page));
        return "item/list";
    }

    @GetMapping("/create")
    public String createItem(Model model) {
        model.addAttribute("item", new GameItem());
        model.addAttribute("rarities", rarityService.getAll());
        return "item/form";
    }

    @PostMapping("/save")
    public String saveItem(@Valid @ModelAttribute("item") GameItem item, BindingResult bindingResult, @RequestParam("file") MultipartFile file, Model model) throws IOException {
        if (bindingResult.hasErrors()) {
            model.addAttribute("item", item);
            model.addAttribute("rarities", rarityService.getAll());
            return "item/form";
        }
        if (!file.isEmpty()) {
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Path path = Paths.get("uploads");
            if (!Files.exists(path)) {
                Files.createDirectories(path);
            }
            Files.copy(file.getInputStream(), path.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);
            item.setItemImage(fileName);
        }
        gameItemService.save(item);
        return "redirect:/items";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        GameItem item = gameItemService.findById(id);
        if (item == null) {
            return "redirect:/items";
        }
        model.addAttribute("item", item);
        model.addAttribute("rarities", rarityService.getAll());
        return "item/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, Model model) {
        gameItemService.delete(id);
        return "redirect:/items";
    }
}
