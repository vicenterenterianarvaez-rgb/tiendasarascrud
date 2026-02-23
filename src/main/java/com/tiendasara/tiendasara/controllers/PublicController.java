package com.tiendasara.tiendasara.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.tiendasara.tiendasara.services.ProductRepository;

@Controller
public class PublicController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/product-list")
    public String showProducts(Model model) {

        model.addAttribute("products", productRepository.findAll());

        return "product-list";
    }

}