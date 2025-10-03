package com.omes.repository;

import com.omes.entity.OTPMeter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OTPMeterRepository extends JpaRepository<OTPMeter, Integer> {

    Optional<OTPMeter> findByMeterNumberAndPhoneNumber(Long meterNumber, String phoneNumber);

}
