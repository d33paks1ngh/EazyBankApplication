package com.Security.config;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.Profile;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Profile("!prod")
public class EazyBandUsernamePwdAuthenticationProvider implements AuthenticationProvider {

   public final RegisterUser registerUser;
   public final PasswordEncoder passwordEncoder;
   public final UserDetailsService userDetailsService;
    @Override
    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String userName=authentication.getName();
        String pwd=authentication.getCredentials().toString();
        UserDetails userDetails= userDetailsService.loadUserByUsername(userName);
//        if(passwordEncoder.matches(pwd,userDetails.getPassword())){
//            return new UsernamePasswordAuthenticationToken(userName,pwd,userDetails.getAuthorities());
//        }
//        else {
//            throw new BadCredentialsException("Invalid Username or Password");
//        }
        return new UsernamePasswordAuthenticationToken(userName,pwd,userDetails.getAuthorities());
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return (UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication));
    }
}
