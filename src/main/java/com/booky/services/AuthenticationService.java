package com.booky.services;

import com.booky.models.AuthenticationRequest;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

public class AuthenticationService {
    private AuthenticationProvider provider;

    public Authentication authenticate(AuthenticationRequest request) {
       return provider.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPsw()));
    }
}
