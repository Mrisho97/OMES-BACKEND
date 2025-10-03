package com.omes.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.omes.entity.Token;

@Repository
public interface TokenRepository extends JpaRepository<Token, Integer> {
	Optional<Token> findByTokenAndMeternumber(String token, Long meternumber);
}
