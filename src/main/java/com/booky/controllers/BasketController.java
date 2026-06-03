package com.booky.controllers;


import com.booky.models.Basket;
import com.booky.services.BasketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;

@Controller
@RequestMapping("/basket")
public class BasketController {

    @Autowired
    private BasketService basketService;
    @GetMapping("")
    public String basket( Model model, Principal principal){
        Basket b = basketService.findBasketUsername(principal);
        model.addAttribute("basket", b);
        return "basket";
    }


    @PostMapping("/add-item")
    public String addItem(@RequestParam("book-id") Long bookId, Principal principal){
        basketService.addItem(bookId, principal);
        return "redirect:/";

    }

    @PostMapping("/remove-item")
    public String removeItem(@RequestParam("item-id") Long itemId, @RequestParam("basket-id")Long basketId, Principal principal){
        basketService.removeItem(itemId, basketId);
        return "redirect:/basket";
    }
}
