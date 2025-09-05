package com.example.session04_spring_mvc.exercise03and04.controller;

import com.example.session04_spring_mvc.exercise03and04.model.Product;
import com.example.session04_spring_mvc.exercise03and04.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    @GetMapping
    public String getProducts(Model model, @RequestParam(name = "searchProductName", required = false) String searchProductName){
        List<Product> products = productService.searchProductName(searchProductName);
        model.addAttribute("products",products);
        model.addAttribute("searchProductName",searchProductName);
        return "listProduct";
    }
}
