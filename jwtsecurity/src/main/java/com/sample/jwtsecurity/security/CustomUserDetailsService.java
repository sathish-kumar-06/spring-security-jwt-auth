package com.sample.jwtsecurity.security;

import com.sample.jwtsecurity.entity.UserEntity;
import com.sample.jwtsecurity.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = userRepository.findByEmailId(username).orElseThrow(() -> new UsernameNotFoundException("USER NOT FOUND"));
        return new CustomUserDetails(user);
    }
}
