package com.example.customer_service.entity;

import com.example.customer_service.enum_constant.Genre;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "customer")
public class Customer {
    @Id
    private Integer id;
    private String name;

    @Enumerated(EnumType.STRING)
    private Genre favoriteGenre;
}
