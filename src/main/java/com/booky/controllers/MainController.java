package com.booky.controllers;

import com.booky.models.Book;
import com.booky.models.SignUpRequest;
import com.booky.services.BookService;
import com.booky.services.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@Controller
@RequestMapping("/")
@Slf4j
public class MainController {
    @Autowired
    private BookService bookService;
    @Autowired
    private UserService userService;

    @Autowired
    public MainController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/")
    public String getLanding(@RequestParam(value = "page", defaultValue = "1") Integer page,  Model model){
        List<Book> books = bookService.findBooksWithAuthors(page);
        model.addAttribute("books", books);
        return "index";
    }

    @GetMapping("/login")
    public String login(@RequestParam(value = "signup", defaultValue = "") String afterSignup, Model model){
        if(Objects.nonNull(afterSignup)  && !afterSignup.isBlank())
            model.addAttribute("signupSuccess", true);
        return "login";
    }

    @GetMapping("/signup")
    public String signup(Model model){
        return "signup";
    }

    @PostMapping("/signup")
    public String signupUser(@ModelAttribute SignUpRequest request,  Model model){
        // check the info of the user
        // redirect to sing up and add some error attributes
        boolean exists = userService.usernameExists(request.getUsername());
        if(exists){
            return "redirect:/signup-failed?error=username_exists";
        }
        // if ok then redirect to log in
        boolean saved = userService.addUser(request);
        if(saved){
            return "redirect:/login?signup=success";
        }
         return "redirect:/signup-failed?error=signup_failed";

    }

    @GetMapping("/auth-failed")
    public String loginError(Model model){
        model.addAttribute("authFailed", true);
        return "login";
    }

    @GetMapping("/logout")
    public String logout(Model model){
        return "logout";
    }

    @GetMapping("/add-book")
    public String registerBook(Model model){
        return "register-book";
    }

    @GetMapping("/search")
    public String search(@RequestParam("query") String query, @RequestParam(value = "page", defaultValue = "1") Integer page,
                         Model model){
        List<Book> books = Objects.isNull(query) || query.isBlank() ? bookService.findBooksWithAuthors(page) : bookService.searchBooksWithAuthors(query, page);
        model.addAttribute("query", query);
        model.addAttribute("books", books);
        return "index";
    }

    @GetMapping("/signup-failed")
    public String failedSignup(@RequestParam("error") String error, Model model){
        model.addAttribute("error", error);
        return "signup";
    }

}
