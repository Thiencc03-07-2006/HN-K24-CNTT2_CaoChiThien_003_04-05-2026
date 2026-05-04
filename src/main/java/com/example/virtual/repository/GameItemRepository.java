package com.example.virtual.repository;

import com.example.virtual.model.GameItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameItemRepository extends JpaRepository<GameItem, Long> {
    Page<GameItem> findByItemNameContainingIgnoreCase(String itemName, Pageable pageable);
    Page<GameItem> findByRarity_Id(Long rarityId, Pageable pageable);
    Page<GameItem> findByItemNameContainingIgnoreCaseAndRarity_Id(String itemName, Long rarityId, Pageable pageable);
}
