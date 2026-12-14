package com.example.demo.infrastructure.es.sync.converter;

import com.example.demo.infrastructure.es.document.ProductDocument;
import com.example.demo.pojo.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper
public interface ProductConverter {
    @Mapping(target = "comment", source = "description")
    ProductDocument convert(Product product);

    List<ProductDocument> convert(List<Product> products);
}
