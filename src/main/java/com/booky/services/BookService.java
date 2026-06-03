package com.booky.services;


import com.booky.models.AddBookRequest;
import com.booky.models.Author;
import com.booky.models.Book;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

@Service
public class BookService {

    private static final Logger log = LoggerFactory.getLogger(BookService.class);
    @Autowired
    private AuthorsService authorsService;
    private final JdbcTemplate jdbcTemplate;
    private final int SIZE = 5;

    @Autowired
    public BookService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public List<Book> findBooksWithAuthors(int page){
        String query = """
                    select b.id as b_id, isbn, title, lang, pages, quantity,
                    author_id, firstname, lastname, dob, price, description
                    from (select b.id, isbn, title, lang, pages, quantity, price, description from book b order by b.id 
                    limit ? offset ?  ) b
                    inner  join book_author ba on  b.id = ba.book_id
                    inner join author a on a.id = ba.author_id
                """;

        final Map<Long, Book> map = new HashMap<>();

        jdbcTemplate.query(query, new RowMapper<Book>() {
            @Override
            public Book mapRow(ResultSet rs, int rowNum) throws SQLException {

                Long bookId = rs.getLong("b_id");

                if(map.containsKey(bookId)){

                    String authFn = rs.getString("firstname");
                    String authLn = rs.getString("lastname");
                    Long authId = rs.getLong("author_id");
                    LocalDate date = rs.getDate("dob") == null ? null : rs.getDate("dob").toLocalDate();
                    Author author = new Author(authId, authFn, authLn, date);
                    map.get(bookId).getAuthors().add(author);

                }else {

                    String isbn = rs.getString("isbn");
                    String title = rs.getString("title");
                    String lang = rs.getString("lang");
                    String desc = rs.getString("description");
                    Integer pages = rs.getInt("pages");
                    Integer quantity = rs.getInt("quantity");
                    Integer price = rs.getInt("price");
                    Book book = new Book(bookId, isbn, title, lang, "", desc, quantity, pages, price, new ArrayList<>());

                    String authFn = rs.getString("firstname");
                    String authLn = rs.getString("lastname");
                    Long authId = rs.getLong("author_id");
                    LocalDate date = Objects.isNull(rs.getDate("dob")) ? null : rs.getDate("dob").toLocalDate();
                    Author author = new Author(authId, authFn, authLn, date);

                    book.getAuthors().add(author);

                    map.put(bookId, book);

                }


                return null;
            }
            // page commence à partir de 1
        },  SIZE, ( SIZE * (page - 1)));



        return new ArrayList<>(map.values());
    }

    public List<Book> findBooksWithAuthorsInBasket(Long basketId) {

        String query = """
                    select b.id as b_id, isbn, title, lang, pages, bt.quantity,
                    author_id, firstname, lastname, dob, price, description
                    from (select b.id, isbn, title, lang, pages, quantity, price, description from book b order by b.id) b
                    inner join book_author ba on  b.id = ba.book_id
                    inner join author a on a.id = ba.author_id
                    inner join basket_items bt on bt.book_id = b.id
                    where bt.basket_id = ?
                """;

        final Map<Long, Book> map = new HashMap<>();

        jdbcTemplate.query(query, new RowMapper<Book>() {
            @Override
            public Book mapRow(ResultSet rs, int rowNum) throws SQLException {

                Long bookId = rs.getLong("b_id");

                if(map.containsKey(bookId)){

                    String authFn = rs.getString("firstname");
                    String authLn = rs.getString("lastname");
                    Long authId = rs.getLong("author_id");
                    LocalDate date = rs.getDate("dob").toLocalDate();
                    Author author = new Author(authId, authFn, authLn, date);
                    map.get(bookId).getAuthors().add(author);

                }else {

                    String isbn = rs.getString("isbn");
                    String title = rs.getString("title");
                    String lang = rs.getString("lang");
                    String desc = rs.getString("description");
                    Integer pages = rs.getInt("pages");
                    Integer quantity = rs.getInt("quantity");
                    Integer price = rs.getInt("price");
                    Book book = new Book(bookId, isbn, title, lang, "", desc, quantity, pages, price, new ArrayList<>());

                    String authFn = rs.getString("firstname");
                    String authLn = rs.getString("lastname");
                    Long authId = rs.getLong("author_id");
                    LocalDate date = Objects.isNull(rs.getDate("dob")) ? null : rs.getDate("dob").toLocalDate();
                    Author author = new Author(authId, authFn, authLn, date);

                    book.getAuthors().add(author);

                    map.put(bookId, book);

                }

                return null;
            }
            // page commence à partir de 1
        }, basketId);
        return new ArrayList<>(map.values());
    }

    public List<Book> searchBooksWithAuthors(String term, Integer page) {

        String query = """
                    select b.id as b_id, isbn, title, lang, pages, quantity,
                    author_id, firstname, lastname, dob, price, description
                    from (select b.id, isbn, title, lang, pages, quantity, price, description from book b order by b.id  limit ?  offset ?) b
                    inner join book_author ba on  b.id = ba.book_id
                    inner join author a on a.id = ba.author_id
                    where title like ?
                """;

        final Map<Long, Book> map = new HashMap<>();

        jdbcTemplate.query(query, new RowMapper<Book>() {
            @Override
            public Book mapRow(ResultSet rs, int rowNum) throws SQLException {

                Long bookId = rs.getLong("b_id");

                if(map.containsKey(bookId)){

                    String authFn = rs.getString("firstname");
                    String authLn = rs.getString("lastname");
                    Long authId = rs.getLong("author_id");
                    LocalDate date = Objects.isNull(rs.getDate("dob")) ? null : rs.getDate("dob").toLocalDate();
                    Author author = new Author(authId, authFn, authLn, date);
                    map.get(bookId).getAuthors().add(author);

                }else {

                    String isbn = rs.getString("isbn");
                    String title = rs.getString("title");
                    String lang = rs.getString("lang");
                    String desc = rs.getString("description");
                    Integer pages = rs.getInt("pages");
                    Integer quantity = rs.getInt("quantity");
                    Integer price = rs.getInt("price");
                    Book book = new Book(bookId, isbn, title, lang, "", desc, quantity, pages, price, new ArrayList<>());

                    String authFn = rs.getString("firstname");
                    String authLn = rs.getString("lastname");
                    Long authId = rs.getLong("author_id");
                    LocalDate date = Objects.isNull(rs.getDate("dob")) ? null :  rs.getDate("dob").toLocalDate();
                    Author author = new Author(authId, authFn, authLn, date);

                    book.getAuthors().add(author);

                    map.put(bookId, book);

                }


                return null;
            }
            // page commence à partir de 1
        },  SIZE, (SIZE * (page - 1)), (term + "%"));



        return new ArrayList<>(map.values());
    }

    @Transactional
    public boolean registerBook(AddBookRequest request) {
        try{
            List<Author> authors = request.getAuthors();
            List<Long> authorsSaved = authorsService.addAuthors(authors);
            SimpleJdbcInsert insert = new SimpleJdbcInsert(jdbcTemplate);
            Map<String, Object> params = Map.of("isbn", request.getIsbn(),
                    "title", request.getTitle(), "lang", "fr",
                    "img","", "pages", request.getPages(),
                    "price", request.getPrice(),  "quantity", request.getQuantity(),
                    "description", request.getDesc());
            Long bookId = insert.withTableName("book").usingGeneratedKeyColumns("id").executeAndReturnKeyHolder(params).getKey().longValue();
            for(Long id : authorsSaved){
                jdbcTemplate.update("insert into book_author(book_id, author_id) values(?,?) ", bookId, id);
            }
            return true;
        }catch (Exception ex ){
            log.error("Errror ", ex);
            return false;
        }

    }

    @Transactional
    public Book findBookById(Long bookId) {

        String query = """
                select b.id as b_id, isbn, title, pages, quantity,lang,
                    price, description
                    from book b
                    where id = ?
                """;
        return jdbcTemplate.queryForObject(query, (rs, i)-> {
            String isbn = rs.getString("isbn");
            String title = rs.getString("title");
            String lang = rs.getString("lang");
            String desc = rs.getString("description");
            Integer pages = rs.getInt("pages");
            Integer quantity = rs.getInt("quantity");
            Integer price = rs.getInt("price");
            Long id = rs.getLong("b_id");
            return new Book(id, isbn, title, lang, "", desc, quantity, pages, price, new ArrayList<>());
        }, bookId);
    }

    @Transactional
    public boolean updateBook(Book book) {

        if(book.getId() == null) return false;

        String query = "update book set isbn = ? , title = ? , pages = ? , quantity = ?, price = ?, description = ? where id = ?";

        return jdbcTemplate.update(query, book.getIsbn(), book.getTitle(),
                book.getPages(), book.getQuantity(), book.getPrice(), book.getDesc(), book.getId()) > 0;

    }

    public boolean removeBookByid(Long bookId) {

        if(Objects.isNull(bookId) || bookId <=  0) return false;

        return jdbcTemplate.update("delete from book where id = ?", bookId) > 0;
    }
}
