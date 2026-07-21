package com.dishawo.backend_api.repository;
import com.dishawo.backend_api.model.PlayerScore;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ScoreRepository extends JpaRepository<PlayerScore, Long> {
    List<PlayerScore> findTop10ByOrderByScoreDesc();
}