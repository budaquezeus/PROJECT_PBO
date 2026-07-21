package com.dishawo.backend_api.controller; // Sesuaikan baris ini

import com.dishawo.backend_api.model.PlayerScore;   // Sesuaikan baris ini
import com.dishawo.backend_api.service.ScoreService; // Sesuaikan baris ini
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/scores")
public class ScoreController {
    @Autowired
    private ScoreService service;

    @GetMapping("/leaderboard")
    public List<PlayerScore> getLeaderboard() {
        return service.getTopScores();
    }

    @PostMapping("/submit")
    public PlayerScore submitScore(@RequestBody PlayerScore score) {
        return service.saveScore(score);
    }
}