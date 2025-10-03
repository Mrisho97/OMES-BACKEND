package com.omes.repository;

import com.omes.entity.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TokenRetrieverRepository extends JpaRepository<Token, Integer> {

    // Fetch all tokens for a meter with status 'later', ordered by transaction time descending
    List<Token> findByMeternumberAndStatusOrderByTransactiontimeDesc(Long meternumber, String status);
}
