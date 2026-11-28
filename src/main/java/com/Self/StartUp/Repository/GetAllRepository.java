package com.Self.StartUp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Self.StartUp.Entity.MenuCategory;

public interface GetAllRepository extends JpaRepository<MenuCategory, Long> {

}