package com.example.virtual.service;

import com.example.virtual.model.GameItem;
import com.example.virtual.repository.GameItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GameItemService {
    private final GameItemRepository gameItemRepository;

    public Page<GameItem> getAll(String keyword,Long rarityId,int page) {
        Pageable pageable = PageRequest.of(page,5);
        if(keyword != null && !keyword.isEmpty()&&rarityId!=null){
            return gameItemRepository.findByItemNameContainingIgnoreCaseAndRarity_Id(keyword,rarityId,pageable);
        }
        if (keyword != null && !keyword.isEmpty()) {
            return gameItemRepository.findByItemNameContainingIgnoreCase(keyword ,pageable);
        }if (rarityId != null) {
            return gameItemRepository.findByRarity_Id(rarityId ,pageable);
        }
        return gameItemRepository.findAll(pageable);
    }

    public Page<GameItem> search(String keyword, Long rarity, Pageable pageable) {
        if (keyword == null || keyword.isEmpty()) {
            keyword="";
        }
        return gameItemRepository.findByItemNameContainingIgnoreCaseAndRarity_Id(keyword, rarity, pageable);
    }

    public GameItem save(GameItem gameItem) {
        return gameItemRepository.save(gameItem);
    }

    public GameItem findById(Long id) {
        return gameItemRepository.findById(id).orElse(null);
    }
    public void delete(Long id) {
        gameItemRepository.deleteById(id);
    }
}
