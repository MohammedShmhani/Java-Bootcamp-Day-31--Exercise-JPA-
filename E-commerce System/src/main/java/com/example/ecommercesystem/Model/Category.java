package com.example.ecommercesystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(columnDefinition = "VARCHAR(100) NOT NULL UNIQUE")
    @NotBlank(message = "CategoryService name must not be blank")
    @Size(min = 3, message = "CategoryService name must be at least 3 characters long")
    private String name;
}
