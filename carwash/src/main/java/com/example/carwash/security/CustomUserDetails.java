package com.example.carwash.security;

import com.example.carwash.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class CustomUserDetails implements UserDetails {

    private final User user;

    public CustomUserDetails(User user){
        this.user = user;
    }

    public User getUser(){ return user;}

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        String role = "ROLE_" + user.getRole().name();

        return List.of(new SimpleGrantedAuthority(role));
    }


    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }
}
