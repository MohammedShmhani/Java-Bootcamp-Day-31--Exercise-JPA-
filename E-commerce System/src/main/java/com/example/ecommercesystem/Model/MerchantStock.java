package com.example.ecommercesystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class MerchantStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "VARCHAR(100) NOT NULL")
    @NotNull(message = "Merchant ID must not be null")
    private String merchantId;

    @Column(columnDefinition = "VARCHAR(100) NOT NULL")
    @NotNull(message = "Product ID must not be null")
    private String productId;

    @Column(columnDefinition = "int NOT NULL ")
    @NotNull(message = "Stock quantity must not be null")
    @Min(value = 10, message = "Stock must be at least 10 at start")
    private int stock;

}
