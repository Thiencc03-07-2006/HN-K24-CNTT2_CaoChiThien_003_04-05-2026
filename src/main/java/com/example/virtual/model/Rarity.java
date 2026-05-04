package com.example.virtual.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "rarity")
@AllArgsConstructor
@NoArgsConstructor
public class Rarity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @NotBlank
    @Length(min = 3, max = 50)
    String name;
    @NotNull
    @DecimalMax("1.0")
    @DecimalMin("0.0")
    Double dropRate;
    @OneToMany(mappedBy = "rarity", cascade = CascadeType.ALL)
    List<GameItem> gameItems;

}
