package net.toubali.demobdccspringdata.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="PRODUCTS")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString @Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private double price;
    private double quantity;


}
