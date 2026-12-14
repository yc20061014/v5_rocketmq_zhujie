package com.example.demo.infrastructure.es.service;

import com.example.demo.infrastructure.es.document.ProductDocument;

import java.io.IOException;
import java.util.List;

public interface ProductEsCRUD {
    ProductDocument SearchById(String id) throws IOException;
    List<ProductDocument> Searchkeyword(String name) throws IOException;
}
