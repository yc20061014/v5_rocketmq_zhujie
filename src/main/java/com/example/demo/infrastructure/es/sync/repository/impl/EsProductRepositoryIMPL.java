package com.example.demo.infrastructure.es.sync.repository.impl;


import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.BulkResponse;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.demo.infrastructure.es.document.ProductDocument;
import com.example.demo.infrastructure.es.sync.converter.ProductConverter;
import com.example.demo.infrastructure.es.sync.repository.EsProductRepository;
import com.example.demo.mapper.ProductMapper;
import com.example.demo.pojo.entity.Product;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;


@Component
@RequiredArgsConstructor
public class EsProductRepositoryIMPL implements EsProductRepository {

    private final ProductMapper productMapper;
    private final ProductConverter productConverter;
    private final ElasticsearchClient EsClient;

    @PostConstruct
    private void init() throws IOException {
        List<Product> products = productMapper.selectList(null);

        List<ProductDocument> documents = productConverter.convert(products);

        //批量写入ES
        BulkResponse response = EsClient.bulk(bulk -> {
            for (ProductDocument document : documents) {
                bulk.operations(op -> op
                        .index(idx -> idx
                                .index("product_index")
                                .id(document.getId().toString())
                                .document(document)
                        )
                );
            }
            return bulk;
        }
        );
        // 检查是否有错误,
        if (response.errors()) {
            // 这里因为返回的response是一个批量操作，所以需要遍历每个item，所以可以打开stream流来遍历
            response.items().stream()
                    .filter(item -> item.error() != null)
                    .forEach(item ->
                            System.err.println(
                                    "商品 ID：" + item.id()
                                            + "，写入失败：" + item.error().reason()
                            )
                    );
        }
    }

    // 将单条商品写入ES
    @Override
    public void save(String name) throws IOException {
        // 使用mp的条件构建器查询商品
        LambdaQueryWrapper<Product> Wrapper = new LambdaQueryWrapper<>();
        // 构建查询条件
        Wrapper.like(Product::getName, name);
        // 执行查询
        Product product = productMapper.selectOne(Wrapper);
        // 检查数据在不在DB里面
        if (product == null) {
            throw new RuntimeException();
        }
        // 单条写入ES
        ProductDocument document = productConverter.convert(product);
        EsClient.index(idx -> idx
                .index("product_index")
                .id(document.getId().toString())
                .document(document)
        );
    }
}
