package com.example.demo.infrastructure.es.service.IMPL;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.GetResponse;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import co.elastic.clients.elasticsearch.core.search.Hit;
import com.example.demo.infrastructure.es.document.ProductDocument;
import com.example.demo.infrastructure.es.service.ProductEsCRUD;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductEsCRUDIMPL implements ProductEsCRUD {

    private final ElasticsearchClient EsClient;

    // 通过EsClient.get方法根据ID来查询ES中的商品
    public ProductDocument SearchById(String id) throws IOException {
        GetResponse<ProductDocument> resp = EsClient.get(g -> g
                        .index("product_index")
                        .id(id),
                ProductDocument.class
        );
        // 判断是否存在商品
        if (resp.found()) {
            return resp.source();
        }
        return null;
    }
    // 通过EsClient.Search方法来搜索ES中的商品(朴实无华的查询)
    public List<ProductDocument> Searchkeyword(String name) throws IOException {
        SearchResponse<ProductDocument> response = EsClient.search(s -> s
                        .index("product_index")
                        .query(q -> q
                            .match(m -> m
                                .field("name")
                                .query(name)
                        )
                ),
                ProductDocument.class
        );
        return response.hits().hits().stream()
                .map(Hit::source)
                .toList();

    }
}
