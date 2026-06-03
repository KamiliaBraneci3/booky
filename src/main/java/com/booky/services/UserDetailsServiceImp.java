package com.booky.services;

import com.booky.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

@Component
public class UserDetailsServiceImp implements UserDetailsService {

    @Autowired
    private UserService userService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User u = userService.findUserByUsername(username);
        if(Objects.isNull(u)) throw new UsernameNotFoundException("User not found");
        return new org.springframework.security.core.userdetails.User(u.getUsername(), u.getPsw(),
                u.getRoles().stream().map(e -> new SimpleGrantedAuthority("ROLE_" + e)).toList());
    }
}
