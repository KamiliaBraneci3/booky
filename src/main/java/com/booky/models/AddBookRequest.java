package com.booky.models;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddBookRequest {
    private String isbn, title, language, imageFilename, desc;
    private Integer quantity, pages;
    private  Integer price;
    private List<Author> authors = new ArrayList<>();
}
