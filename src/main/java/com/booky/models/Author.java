package com.booky.models;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Author {
    private Long id;
    private String firstname;
    private String lastname;
    private LocalDate dob;
}
