package com.dishawo.backend_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class PlayerScore {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private Integer score;
}