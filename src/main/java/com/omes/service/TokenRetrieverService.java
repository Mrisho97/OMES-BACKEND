package com.omes.service;

import com.omes.entity.Token;
import com.omes.repository.TokenRetrieverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TokenRetrieverService {

    @Autowired
    private TokenRetrieverRepository tokenRepository;

    public Map<String, Object> getTokens(Long meternumber) {
        Map<String, Object> response = new HashMap<>();

        if (meternumber == null) {
            response.put("error", "Missing meter number");
            return response;
        }

        List<Token> tokens = tokenRepository.findByMeternumberAndStatusOrderByTransactiontimeDesc(meternumber, "later");

        response.put("success", true);
        response.put("data", tokens);

        return response;
    }
}
