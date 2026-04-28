package com.example.artwork.controller;

import com.example.artwork.model.dto.ArtworkDTO;
import com.example.artwork.service.ArtworkService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/artworks")
@RequiredArgsConstructor
public class ArtworkController {
    private final ArtworkService service;

    @GetMapping
    public String index(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "") String keyword, Model model) {
        Page<ArtworkDTO> data = service.searchAndPaginate(keyword, page);
        model.addAttribute("list", data.getContent());
        model.addAttribute("total", data.getTotalPages());
        model.addAttribute("current", page);
        model.addAttribute("keyword", keyword);
        return "index";
    }

    @GetMapping("/form")
    public String form(@RequestParam(required = false) Long id, Model model) {
        model.addAttribute("artwork", id != null ? service.findById(id) : new ArtworkDTO());
        return "form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("artwork") ArtworkDTO dto, BindingResult res, RedirectAttributes ra) {
        if (res.hasErrors()) return "form";
        service.save(dto);
        ra.addFlashAttribute("msg", "Thành công!");
        return "redirect:/artworks";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        service.delete(id);
        ra.addFlashAttribute("msg", "Đã xóa!");
        return "redirect:/artworks";
    }
}