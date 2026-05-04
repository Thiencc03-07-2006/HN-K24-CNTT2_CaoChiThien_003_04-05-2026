package com.example.virtual.model;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDate;

@Entity
@Data
@Table(name="game_item")
@AllArgsConstructor
@NoArgsConstructor
public class GameItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @NotBlank
    @Length(min = 5, max = 150)
    String itemName;
    @NotBlank
    String gameTitle;
    Double marketPrice;
    @NotNull
    @PastOrPresent
    LocalDate dropDate;
    @NotBlank
    String itemImage;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rarity_id")
    Rarity rarity;
    Boolean isTradeable;
}
