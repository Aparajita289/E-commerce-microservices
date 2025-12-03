package com.product.ProductService.service;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class CacheService {

    private final CacheManager cacheManager;

    public void getCacheContent(String cacheName){
        Cache cache = cacheManager.getCache(cacheName);
        if(cache==null)
            System.out.println("Cache not found");
        else
            System.out.println(cache.getNativeCache());
    }
}
