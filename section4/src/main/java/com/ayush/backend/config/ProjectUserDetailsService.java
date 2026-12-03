package com.ayush.backend.config;

import com.ayush.backend.models.CustomerModel;
import com.ayush.backend.repositories.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectUserDetailsService implements UserDetailsService {
    private final CustomerRepository customerRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       CustomerModel customerModel = this.customerRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException(String.format("Such user not found with email: %s", username)));

       List<GrantedAuthority> authorities= List.of(new SimpleGrantedAuthority(customerModel.getRole()));

       return new User(customerModel.getEmail(), customerModel.getPassword(), authorities);
    }
}
