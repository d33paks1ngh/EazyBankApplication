package com.Security.config;

import com.Security.model.Customer;
import com.Security.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class EazyBankUserDetailsService implements UserDetailsService {
    /**
     * @param username the username identifying the user whose data is required.
     * @return
     * @throws UsernameNotFoundException
     */


    private final CustomerRepository customerRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       Customer customer= customerRepository.findByEmail(username).orElseThrow(()-> new UsernameNotFoundException("user not found"));
        List<GrantedAuthority> authorities=List.of(new SimpleGrantedAuthority(customer.getRole()));
    return new User(customer.getEmail(),customer.getPwd(),authorities);
    }
}
