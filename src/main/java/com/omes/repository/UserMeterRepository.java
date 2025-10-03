package com.omes.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.omes.entity.UserMeter;

@Repository
public interface UserMeterRepository extends JpaRepository<UserMeter, Long> {

}
