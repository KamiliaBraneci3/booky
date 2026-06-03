package com.booky.models;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Basket {

    private Long id;
    private List<Book> items = new ArrayList<>();
}
