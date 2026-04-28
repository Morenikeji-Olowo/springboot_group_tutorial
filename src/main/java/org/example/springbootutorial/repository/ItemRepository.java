package org.example.springbootutorial.repository;

import org.example.springbootutorial.models.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
}
