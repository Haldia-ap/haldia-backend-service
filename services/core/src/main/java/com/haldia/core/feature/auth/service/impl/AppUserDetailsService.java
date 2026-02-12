package com.haldia.core.feature.auth.service.impl;

import com.haldia.db.contracts.entities.auth.AuthUserEntity;
import com.haldia.db.contracts.interfaces.auth.AuthUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class AppUserDetailsService implements UserDetailsService {

  @Autowired
  private AuthUserRepository userRepository;

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    AuthUserEntity user = userRepository.findByUsername(username)
                                        .orElseThrow(() -> new UsernameNotFoundException("User not found"));

    return User.builder()
               .username(user.getUsername())
               .password(user.getPassword())
               .roles(user.getRole())
               .build();
  }
}
