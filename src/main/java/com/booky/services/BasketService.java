package com.booky.services;

import com.booky.models.Basket;
import com.booky.models.Book;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.Principal;
import java.util.List;

@Service
public class BasketService {

    private static final Logger log = LoggerFactory.getLogger(BasketService.class);
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private  UserService userService;
    @Autowired
    private BookService bookService;


    @Transactional
    public boolean createBasket(Principal principal){
        String username = principal.getName();
        Long userId = userService.findIdByUsername(username);
        String query = "insert into basket(user_id, status) values (?, 'PENDING')";
        return jdbcTemplate.update(query, userId) > 0;

    }


    public Long findBasketIdByUsername(Principal principal){
        String username = principal.getName();
        String query = "select b.id from basket b inner join users u on u.id = b.user_id where username = ? and status = 'PENDING'";
        return jdbcTemplate.queryForObject(query, (rs, i)-> rs.getLong(1), username);

    }

    public Basket findBasketUsername(Principal principal){
       try {
           Long id = findBasketIdByUsername(principal);
           List<Book> books = bookService.findBooksWithAuthorsInBasket(id);
           return new Basket(id, books);
       }catch (Exception e){
           return Basket.builder().build();
       }

    }

    public boolean addItem(Long bookId, Principal principal){
        Long basketId = 0L;
        try{
            basketId = findBasketIdByUsername(principal);
        }catch (Exception e){
            log.info("user does not have a basket creating one");
            createBasket(principal);
            basketId = findBasketIdByUsername(principal);
        }
        String queryInsert = "insert into basket_items(basket_id, book_id) values(?,?)";
        String queryUpdate = "update  basket_items set quantity = quantity + 1 where book_id = ? and basket_id = ?";

        boolean present = jdbcTemplate.queryForObject("select count(*) from basket_items where basket_id = ? and book_id = ?", (rs, i)-> rs.getInt(1), basketId, bookId) > 0;
        if(present){
          return jdbcTemplate.update(queryUpdate, bookId, basketId) > 0;
        }
        // check if already present

        return jdbcTemplate.update(queryInsert, basketId, bookId) > 0;
    }

    public boolean removeItem(Long itemId, Long basketId){
        String query = "delete from basket_items where book_id = ? and basket_id = ?";
        return jdbcTemplate.update(query, itemId, basketId) > 0;
    }
}
