package com.Self.StartUp.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.Self.StartUp.Entity.ShopOwner;
import com.Self.StartUp.Repository.ShopOwnerRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private ShopOwnerRepository repository;

    @Override
    public UserDetails loadUserByUsername(String mobile)
            throws UsernameNotFoundException {

        ShopOwner owner = repository.findByMobile(mobile)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Mobile number not found"));

        return User.builder()
                .username(owner.getMobile())
                .password(owner.getPassword())
                .roles(owner.getRole())
                .build();
    }
}