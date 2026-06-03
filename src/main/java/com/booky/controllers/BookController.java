package com.booky.controllers;

import com.booky.models.AddBookRequest;
import com.booky.models.Book;
import com.booky.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/add-book")
    public String registerBookForm(Model model){
        AddBookRequest book = new AddBookRequest();
        model.addAttribute("book", book);
        return "register-book";
    }

    @GetMapping("/edit-book")
    @PreAuthorize("hasRole('LIBRARIAN')")
    public String editBookForm(@RequestParam("book-id") Long bookId, Model model){
        Book book = bookService.findBookById(bookId);
        model.addAttribute("book", book);
        return "edit-book";
    }

    @PostMapping("/delete-book")
    @PreAuthorize("hasRole('LIBRARIAN')")
    public String deleteBook(@RequestParam("book-id") Long bookId, Model model){
        boolean b  = bookService.removeBookByid(bookId);
        if(b) {
            return "redirect:/";
        }
        model.addAttribute("error", true);
        model.addAttribute("error_text", "Could not delete book");
        return "index";
    }

    @PostMapping("/edit-book")
    @PreAuthorize("hasRole('LIBRARIAN')")
    public String editBookSuccess(@ModelAttribute Book book, Model model){
        boolean b = bookService.updateBook(book);
        if(b){
            return "redirect:/book/edit-book-success?title=" + book.getTitle();
        }
        model.addAttribute("error", true);
        model.addAttribute("error_text", "An error occurred while saving your changes");
        return "edit-book";
    }

    @PostMapping("/add-book")
    @PreAuthorize("hasRole('LIBRARIAN')")
    public String registerBook(@ModelAttribute AddBookRequest request,  Model model){

        if(bookService.registerBook(request)){
            return "redirect:/book/registration-success?title=" + request.getTitle();
        }
        model.addAttribute("error", "An error occurred while saving");
        return "register-book";
    }

    @GetMapping("/registration-success")
    public String registrationSuccess (@RequestParam("title") String title, Model model){
        model.addAttribute("title", title);
        return "reg-success";
    }

    @GetMapping("/edit-book-success")
    public String editSuccess (@RequestParam("title") String title, Model model){
        model.addAttribute("title", title);
        return "edit-success";
    }

}
