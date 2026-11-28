package com.Self.StartUp.Service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Self.StartUp.Request.CreateShopRequest;
import com.Self.StartUp.Entity.ShopOwner;
import com.Self.StartUp.Entity.Shops;
import com.Self.StartUp.Entity.SubscriptionPlan;
import com.Self.StartUp.Repository.ShopOwnerRepository;
import com.Self.StartUp.Repository.ShopsRepository;
import com.Self.StartUp.Repository.SubscriptionPlanRepository;

@Service
public class ShopsService {

    @Autowired
    private ShopsRepository shopsRepository;

    @Autowired
    private ShopOwnerRepository shopOwnerRepository;

    @Autowired
    private SubscriptionPlanRepository subscriptionPlanRepository;


    // CREATE SHOP

    @Transactional
    public Shops SaveShopsData(CreateShopRequest request, String mobile) {

        // Find shop owner
        ShopOwner owner = shopOwnerRepository.findByMobile(mobile)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Owner not found with mobile: " + mobile));


        // Find selected subscription plan
        SubscriptionPlan plan = subscriptionPlanRepository
                .findById(request.getPlanId())
                .orElseThrow(() -> new RuntimeException(
                        "Subscription plan not found"));


        // Check whether plan is active
        if (!Boolean.TRUE.equals(plan.getIsActive())) {
            throw new RuntimeException("This subscription plan is unavailable");
        }


        // Create new shop
        Shops shop = new Shops();

        shop.setOwner(owner);

        shop.setShopName(request.getShopName());

        shop.setDescription(request.getDescription());

        shop.setAddress(request.getAddress());

        shop.setMobile(request.getMobile());

        shop.setLogoUrl(request.getLogoUrl());

        shop.setPlan(plan);

        shop.setShopId(null);


        // Free plan activation
        if (plan.getPrice().signum() == 0) {

            shop.setIsActive(true);

            shop.setValidUntil(
                    LocalDateTime.now().plusMonths(plan.getDurationMonths())
            );

        } else {

            // Paid plan: wait for successful payment
            shop.setIsActive(false);

            shop.setValidUntil(null);
        }

        return shopsRepository.save(shop);
    }


    // AUTOMATICALLY DEACTIVATE EXPIRED SHOPS

    @Scheduled(cron = "0 0 * * * *")
    @Transactional
    public void checkAndDeactivateExpiredShops() {

        int updatedCount = shopsRepository
                .deactivateExpiredShops(LocalDateTime.now());

        if (updatedCount > 0) {
            System.out.println(
                    "Deactivated " + updatedCount + " expired shops."
            );
        }
    }


    // ACTIVATE PAID SUBSCRIPTION AFTER PAYMENT SUCCESS

    @Transactional
    public Shops activateSubscriptionAfterPayment(Long shopId) {

        Shops shop = shopsRepository.findById(shopId)
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        SubscriptionPlan plan = shop.getPlan();

        if (plan == null) {
            throw new RuntimeException("Subscription plan not found");
        }

        if (plan.getPrice().signum() <= 0) {
            throw new RuntimeException("This is a free subscription plan");
        }

        LocalDateTime now = LocalDateTime.now();

        shop.setValidUntil(
                now.plusMonths(plan.getDurationMonths())
        );

        shop.setIsActive(true);

        return shopsRepository.save(shop);
    }
}