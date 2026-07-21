package com.dishawo.backend_api.engine;

import com.dishawo.backend_api.model.GameState;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/engine")
@CrossOrigin(origins = "*") // Agar bisa diakses oleh UI browser
public class GameController {

    // Data posisi pesawat yang tersimpan di server
    private int playerX = 180; // Posisi tengah layar simulasi kita
    private int playerY = 550; 

    @GetMapping("/status")
    public GameState getStatus() {
        GameState state = new GameState();
        state.setUsername("Player1");
        state.setCurrentScore(0);
        state.setHealth(100);
        // Kita kirim koordinat X dan Y agar UI tahu posisi pesawat
        state.setX(playerX);
        state.setY(playerY);
        return state;
    }

    @PostMapping("/move")
    public GameState movePlayer(@RequestParam String direction) {
        switch (direction.toUpperCase()) {
            case "W": playerY -= 10; break;
            case "S": playerY += 10; break;
            case "A": playerX -= 10; break;
            case "D": playerX += 10; break;
        }
        return getStatus(); // Kirim status terbaru setelah bergerak
    }
}