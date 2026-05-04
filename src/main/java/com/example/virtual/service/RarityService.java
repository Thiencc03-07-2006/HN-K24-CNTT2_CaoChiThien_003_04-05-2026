package com.example.virtual.service;

import com.example.virtual.model.GameItem;
import com.example.virtual.model.Rarity;
import com.example.virtual.repository.GameItemRepository;
import com.example.virtual.repository.RarityRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RarityService {
    private final RarityRepository rarityRepository;
    private final GameItemRepository gameItemRepository;


    public List<Rarity> getAll() {
        return rarityRepository.findAll();
    }

    public Rarity save(Rarity rarity) {
        return rarityRepository.save(rarity);
    }

    public Rarity getById(Long id) {
        return rarityRepository.findById(id).orElse(null);
    }

    @Transactional
    public void delete(Long id) {
        List<GameItem> items = gameItemRepository.findAll();
        for (GameItem gameItem : items) {
            if (gameItem.getRarity() != null && gameItem.getRarity().getId().equals(id)) {
                gameItem.setRarity(null);
            }
        }
        rarityRepository.deleteById(id);
    }
}
