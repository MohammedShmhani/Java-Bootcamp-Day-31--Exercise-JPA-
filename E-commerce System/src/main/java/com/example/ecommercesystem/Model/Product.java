package com.example.ecommercesystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @Column(columnDefinition = "VARCHAR(100) NOT NULL ")
    @NotBlank(message = "Name must not be blank")
    @Size(min = 3, message = "Name must be at least 3 characters long")
    private String name;

    @Column(columnDefinition = "DOUBLE NOT NULL ")
    @NotNull(message = "Price must not be null")
    @Positive(message = "Price must be a positive number")
    private double price;

    @Column(columnDefinition = "VARCHAR(100) NOT NULL")
    @NotNull(message = "Category ID must not be null")
    private String categoryID;

}
