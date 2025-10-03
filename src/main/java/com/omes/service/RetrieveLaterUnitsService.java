package com.omes.service;

import com.omes.entity.Token;
import com.omes.repository.RetrieveLaterUnitsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RetrieveLaterUnitsService {

    @Autowired
    private RetrieveLaterUnitsRepository retrieveLaterUnitsRepository;

    public Optional<Token> findByTokenAndMeterNo(String token, Long meternumber) {
        return retrieveLaterUnitsRepository.findByTokenAndMeternumber(token, meternumber);
    }
}
