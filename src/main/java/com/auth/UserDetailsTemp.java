package com.auth;

import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.model.User;


public class UserDetailsTemp implements UserDetails {

    User user;

    public UserDetailsTemp(User user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return null;
    }

    @Override
    public String getPassword() {
        String userName = user.getPassword();
        return userName;
    }

    @Override
    public String getUsername() {
            String userName = user.getUsername();
            return userName;
    }

}
