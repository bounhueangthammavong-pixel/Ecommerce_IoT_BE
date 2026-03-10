package com.example.test.service.impl;

import com.example.test.model.RedisToken;
import com.example.test.repository.RedisTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RedisTokenService {

    private final RedisTokenRepository redisTokenRepository;

    public void save(RedisToken redisToken){
        redisTokenRepository.save(redisToken);
    }

    public void delete(String id){
        redisTokenRepository.deleteById(id);
    }

    public boolean existsById(String id){
        return redisTokenRepository.existsById(id);
    }
}
