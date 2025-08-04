package com.example.ecommercesystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "VARCHAR(100) NOT NULL ")
    @NotBlank(message = "Username must not be blank")
    @Size(min = 5, message = "Username must be at least 5 characters long")
    private String username;

    @Column(columnDefinition = "VARCHAR(100) NOT NULL ")
    @NotBlank(message = "Password must not be blank")
    @Size(min = 6, message = "Password must be at least 6 characters long")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d).+$", message = "Password must contain letters and numbers")
    private String password;

    @Column(columnDefinition = "VARCHAR(100) NOT NULL")
    @NotBlank(message = "Email must not be blank")
    @Email(message = "Invalid email format")
    private String email;

    @Column(columnDefinition = "VARCHAR(20) NOT NULL ")
    @NotBlank(message = "Role must not be blank")
    @Pattern(regexp = "^(Admin|Customer)$", message = "Role must be either Admin or Customer")
    private String role;

    @Column(columnDefinition = "Float NOT NULL ")
    @NotNull(message = "Balance must not be null")
    @Positive(message = "Balance must be a positive number")
    private Double balance;

}
