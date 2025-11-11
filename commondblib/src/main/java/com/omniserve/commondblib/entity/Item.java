package com.omniserve.commondblib.entity;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Check;

@Data
@Builder
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Check(constraints = "item_price >= 0")
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String itemId;

    @Column(nullable = false)
    private String itemName;

    private String itemDescription;

    public Item(String itemName, String itemDescription, double itemPrice, String itemImgUrl) {
        this.itemName = itemName;
        this.itemDescription = itemDescription;
        this.itemPrice = itemPrice;
        this.itemImgUrl = itemImgUrl;
    }

    @Column(nullable = false)
    private double itemPrice;

    @Column(nullable = false)
    private String itemImgUrl;
}

