package edu.unam.practica_uno.security.service;


import edu.unam.practica_uno.auth.model.UserInfo;
import edu.unam.practica_uno.auth.repository.UserInfoRepository;
import edu.unam.practica_uno.security.model.UserDetailsImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Slf4j
@Component
public class UserDetailsServiceImpl implements UserDetailsService {
    private final UserInfoRepository userInfoRepository;

    @Autowired
    public UserDetailsServiceImpl(UserInfoRepository userInfoRepository) {
        this.userInfoRepository = userInfoRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        log.info("Security - UserDetailsServiceImpl.loadUserByUsername {}", username);

        UserInfo userInfo = Optional.ofNullable(userInfoRepository.findByUseEmail(username))
                .orElseThrow(() -> new UsernameNotFoundException("User not found in database"));

        return UserDetailsImpl.build(userInfo);
    }
}
