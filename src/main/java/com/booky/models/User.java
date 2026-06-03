package com.booky.models;

import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    private Long id;
    private String username, firstname, lastname, psw;
    private LocalDate dob;
    private List<String> roles = new ArrayList<>();
}
