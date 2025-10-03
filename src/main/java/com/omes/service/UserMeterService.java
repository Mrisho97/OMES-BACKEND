package com.omes.service;

import com.omes.entity.UserMeter;
import com.omes.repository.UserMeterRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserMeterService {

    @Autowired
    private UserMeterRepository userMeterRepository;

    // Find by meter ID
    public Optional<UserMeter> getMeterById(Long meterId) {
        return userMeterRepository.findById(meterId);
    }
}
