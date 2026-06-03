package com.booky.services;

import com.booky.models.SignUpRequest;
import com.booky.models.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);
    @Autowired
    private JdbcTemplate jdbcTemplate;


    @Transactional(readOnly = true)
    public User findUserByUsername(String username){
        if(Objects.isNull(username) || username.isBlank()) return  null;
        String query = """ 
select u.id as u_id, firstname, lastname, username, psw, dob, role_name
from users u inner join role_users ro on ro.user_id = u.id
inner join roles r on r.id = ro.role_id
 where username = ? 
""";
        Map<String, User> map = new HashMap<>();
        jdbcTemplate.queryForObject(query, (rs, i)-> {

            String usr = rs.getString("username");
            if(map.containsKey(usr)){
                map.get(usr).getRoles().add(rs.getString("role_name"));
            }else {
                User u = User.builder()
                        .id(rs.getLong("u_id"))
                        .username(rs.getString("username"))
                        .firstname(rs.getString("firstname"))
                        .lastname(rs.getString("lastname"))
                        .psw(rs.getString("psw"))
                        .dob(rs.getDate("dob").toLocalDate())
                        .roles(new ArrayList<>())
                        .build();
                u.getRoles().add(rs.getString("role_name"));
                map.put(usr, u);
            }

            return null;

        }, username);
        return map.get(username);
    }

    @Transactional(readOnly = true)
    public boolean usernameExists(String username){

        if(Objects.isNull(username)) throw new IllegalArgumentException("username cannot be null");

        String query = "select count(*) as _count from users where username = ?";

        Integer count = jdbcTemplate.queryForObject(query, (rs, i) -> rs.getInt("_count"), username);
        return count > 0;
    }


    @Transactional
    public boolean addUser(SignUpRequest request) {
        try {
            // Insert user and retrieve generated ID
            int userId = insertUserAndGetId(request);
            // Assign role to the user
            boolean roleAssigned = assignRoleToUser(request.getRole(), userId);
            return roleAssigned;
        } catch (Exception e) {
            log.error("Error occurred while adding user", e);
            return false;
        }
    }

    private int insertUserAndGetId(SignUpRequest request) {
        String query = "INSERT INTO users (firstname, lastname, dob, username, psw) VALUES (?, ?, ?, ?, ?)";
        String getLastUserIdQuery = "select id from users order by id desc limit 1";
        try {
            jdbcTemplate.update(query, request.getFirstname(), request.getLastname(), request.getDob(),
                    request.getUsername(), request.getPassword());
            // get the user's id
            Integer userId = jdbcTemplate.queryForObject(getLastUserIdQuery, Integer.class);
            return userId;
        }catch (Exception e){
            log.error("Could not insert user", e);
        }
        return -1;
    }

    private boolean assignRoleToUser(int roleId, int userId) {
        String roleQuery = "INSERT INTO role_users (role_id, user_id) VALUES (?, ?)";
        int rowsUpdated = jdbcTemplate.update(roleQuery, roleId, userId);

        if (rowsUpdated > 0) {
            log.info("Role assigned successfully: roleId={}, userId={}", roleId, userId);
        } else {
            log.warn("Failed to assign role: roleId={}, userId={}", roleId, userId);
        }
        return rowsUpdated > 0;
    }

    @Transactional
    public Long findIdByUsername(String username){

        if(Objects.isNull(username)) throw new IllegalArgumentException("username cannot be null");

        return jdbcTemplate.queryForObject("Select id from users where username = ?",(rs, i)-> rs.getLong("id"),
                username);

    }
}
