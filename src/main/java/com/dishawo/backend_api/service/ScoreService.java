package com.dishawo.backend_api.service;

import com.dishawo.backend_api.model.PlayerScore;
import com.dishawo.backend_api.repository.ScoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ScoreService {
    @Autowired
    private ScoreRepository repository;

    public List<PlayerScore> getTopScores() {
        return repository.findTop10ByOrderByScoreDesc();
    }

    public PlayerScore saveScore(PlayerScore score) {
        return repository.save(score);
    }
}