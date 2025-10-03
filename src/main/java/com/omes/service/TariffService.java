package com.omes.service;

import com.omes.entity.Tariff;
import com.omes.repository.TariffRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TariffService {

    @Autowired
    private TariffRepository tariffRepository;

    public Optional<Tariff> getTariffByIndex(Integer tariffIndex) {
        return tariffRepository.findById(tariffIndex);
    }
}
