package com.omes.repository;

import com.omes.entity.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RetrieveLaterUnitsRepository extends JpaRepository<Token, Integer> {
    Optional<Token> findByTokenAndMeternumber(String token, Long meternumber);
}
