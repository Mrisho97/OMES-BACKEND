package com.omes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.omes.entity.Tariff;

@Repository
public interface TariffRepository extends JpaRepository<Tariff, Integer> {

}
