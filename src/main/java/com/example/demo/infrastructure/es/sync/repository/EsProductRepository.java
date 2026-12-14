package com.example.demo.infrastructure.es.sync.repository;


import com.example.demo.pojo.entity.Product;

import java.io.IOException;

public interface EsProductRepository {
    void save(String name) throws IOException;
}
