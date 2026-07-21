package com.dishawo.backend_api.model;

import lombok.Data;

@Data
public class GameState {
    private String username;
    private int health;
    private int currentScore;
    private boolean isGameOver;
    // Tambahkan dua baris ini:
    private int x;
    private int y;
}