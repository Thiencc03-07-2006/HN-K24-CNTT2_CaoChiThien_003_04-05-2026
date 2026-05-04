package com.example.virtual;

import com.example.virtual.model.GameItem;
import com.example.virtual.model.Rarity;
import com.example.virtual.repository.GameItemRepository;
import com.example.virtual.repository.RarityRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class VirtualApplication {

    public static void main(String[] args) {
        SpringApplication.run(VirtualApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(RarityRepository rarityRepo,
                               GameItemRepository itemRepo) {
        return args -> {
            if (rarityRepo.count() > 0) return;
            Rarity legendary = new Rarity();
            legendary.setName("Legendary");
            legendary.setDropRate(0.01);
            Rarity epic = new Rarity();
            epic.setName("Epic");
            epic.setDropRate(0.05);
            Rarity rare = new Rarity();
            rare.setName("Rare");
            rare.setDropRate(0.1);
            rarityRepo.saveAll(List.of(legendary, epic, rare));
            List<GameItem> items = List.of(
                    createItem("item1", "1", 5000.0, legendary),
                    createItem("item2", "1", 3000.0, legendary),
                    createItem("item3", "1", 2000.0, legendary),
                    createItem("item4", "1", 1500.0, legendary),

                    createItem("item5", "2", 500.0, epic),
                    createItem("item6", "2", 700.0, epic),
                    createItem("item7", "2", 600.0, epic),
                    createItem("item8", "2", 450.0, epic),

                    createItem("item9", "3", 100.0, rare),
                    createItem("item10", "3", 120.0, rare),
                    createItem("item11", "3", 90.0, rare),
                    createItem("item12", "3", 80.0, rare)
            );
            itemRepo.saveAll(items);
        };
    }
    private GameItem createItem(String name, String game, Double price, Rarity rarity) {
        GameItem item = new GameItem();
        item.setItemName(name);
        item.setGameTitle(game);
        item.setMarketPrice(price);
        item.setDropDate(LocalDate.now());
        item.setIsTradeable(true);
        item.setRarity(rarity);
        return item;
    }
}
