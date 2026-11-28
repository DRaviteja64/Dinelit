package com.Self.StartUp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Self.StartUp.Entity.ShopOwner;
import com.Self.StartUp.Entity.Shops;
import com.Self.StartUp.Repository.GetAllRepository;
import com.Self.StartUp.Repository.ShopOwnerRepository;
import com.Self.StartUp.Repository.ShopsRepository;

@Service
public class GetAllShopsService {

    @Autowired
    private GetAllRepository menuCategoryRepository;

    @Autowired
    private ShopOwnerRepository shopOwnerRepository;

    @Autowired
    private ShopsRepository shopsRepository;

    public List<Shops> getMyShops(String mobile) {

        ShopOwner owner = shopOwnerRepository.findByMobile(mobile)
                .orElseThrow(() -> new RuntimeException("Owner not found"));

        return shopsRepository.findAllByOwner(owner);
    }
}