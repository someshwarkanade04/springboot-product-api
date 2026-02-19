package com.someshwar.productapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.someshwar.productapi.entity.Item;

@Repository
public interface ItemRepository extends JpaRepository<Item, Integer> {
}

