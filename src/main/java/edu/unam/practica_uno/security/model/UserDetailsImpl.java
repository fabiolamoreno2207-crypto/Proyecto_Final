package edu.unam.practica_uno.security.model;


import edu.unam.practica_uno.auth.model.UserInfo;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

public class UserDetailsImpl implements UserDetails {
    private final UserInfo userInfo;

    public UserDetailsImpl(UserInfo userInfo) {
        this.userInfo = userInfo;
    }

    public static UserDetailsImpl build(UserInfo user) {
        return new UserDetailsImpl(user);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (userInfo.getRole() == null) {
            return Collections.emptySet();
        }
        // Solo un rol por usuario
        return Collections.singleton(new SimpleGrantedAuthority("ROLE_" +userInfo.getRole().getUsrRoleName()));
    }

    @Override
    public String getUsername() {
        return this.userInfo.getUseEmail();
    }

    @Override
    public String getPassword() {
        return userInfo.getUsePasswd();
    }

    public Long getId() {
        return userInfo.getUseId();
    }

    public String getName() {
        return userInfo.getUseName();
    }

    public String getEmail() {
        return userInfo.getUseEmail();
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

}
