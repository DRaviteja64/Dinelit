package com.Self.StartUp.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "shop_tables")
@Setter
@Getter
public class ShopTable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "table_id")
    private Long tableId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shop_id", nullable = false)
    private Shops shop;

    @Column(name = "table_number", nullable = false, length = 20)
    private String tableNumber;

    @Column(name = "table_capacity")
    private Integer tableCapacity;

    @Column(name = "table_status", length = 20, nullable = false)
    private String tableStatus = "INACTIVE";

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }
}