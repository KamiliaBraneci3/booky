package com.booky.services;

import com.booky.models.Author;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class AuthorsService {

    @Autowired
    private JdbcTemplate jdbcTemplate;


    @Transactional
    public boolean addAuthor(Author a){
        return jdbcTemplate.update("insert into author(firstname, lastname) values(?,?)",
                a.getFirstname(), a.getLastname()) > 0;
    }

    @Transactional
    public List<Long> addAuthors(List<Author> authors){
        Map<String, Object> param;

        List<Long> ids = new ArrayList<>();
        for(Author a : authors){
            param = Map.of("firstname", a.getFirstname(), "lastname", a.getLastname());
            KeyHolder holder = new SimpleJdbcInsert(jdbcTemplate).withTableName("author").usingGeneratedKeyColumns("id").executeAndReturnKeyHolder(param);
            ids.add(holder.getKey().longValue());
        }
        return ids;
    }
}
