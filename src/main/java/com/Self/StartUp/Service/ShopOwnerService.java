package com.Self.StartUp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.Self.StartUp.Entity.ShopOwner;
import com.Self.StartUp.Exception.ShopOwnerRegisterException;
import com.Self.StartUp.Repository.ShopOwnerRepository;

@Service
public class ShopOwnerService {

	@Autowired
	public ShopOwnerRepository shopOwnerRepository;
	
	@Autowired
	public PasswordEncoder passwordEncoder;
	
	public ShopOwner SaveShopOwner(ShopOwner s) {
		
		 if (shopOwnerRepository.existsByEmail(s.getEmail())) {
	            throw new ShopOwnerRegisterException("Duplicate email: " + s.getEmail() + " is already registered.");
	        }
	        if (shopOwnerRepository.existsByMobile(s.getMobile())) {
	            throw new ShopOwnerRegisterException("Duplicate mobile number: " + s.getMobile() + " is already registered.");
	        }

		
		ShopOwner s1=new ShopOwner();
		s1.setEmail(s.getEmail());
		s1.setFullName(s.getFullName());
		s1.setMobile(s.getMobile());
		s1.setPassword(passwordEncoder.encode(s.getPassword()));
		return shopOwnerRepository.save(s1);
	}
}
