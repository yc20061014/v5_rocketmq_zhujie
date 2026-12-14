package com.example.demo.infrastructure.es.index;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.mapping.DynamicMapping;
import co.elastic.clients.elasticsearch.indices.CreateIndexResponse;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class ProductIndex {

    private final ElasticsearchClient EsClient;

    @PostConstruct
    public void productInit() {
        try{
            boolean exists = EsClient.indices()
                    .exists(e -> e.index("product_index"))
                    .value();
            if (!exists) {
                CreateIndexResponse response = EsClient.indices().create(c -> c
                        .index("product_index")
                        .settings(s -> s
                                .numberOfShards("1")
                                .numberOfReplicas("0")
                                .refreshInterval(t -> t.time("5s")))
                        .mappings(m -> m
                                .dynamic(DynamicMapping.Strict)
                                //当新增文档的时候document()这里面的java类会按位入座
                                .properties("id", p -> p.long_(l -> l))
                                //字段名name的会跑到这里
                                .properties("name", p -> p.text(t -> t
                                        //字段名称name，字段类型text
                                        //analyzer() 索引时分词 这个就是当我们字段的值填入之后，比如“机械键盘”
                                        //那么他可能会分成
                                        //“机械”“键盘”之类的索引，用户搜机械那么就会搜到
                                        .analyzer("ik_max_word")
                                        //这个是搜索时用的分词器
                                        //searchAnalyzer()搜索时分词
                                        //简单来说就是用户输入的词会被分词,比如“机械键”,那么就会分成 机械 键
                                        //这些就会被分为关键词匹配上，从而匹配搜索结果
                                        .searchAnalyzer("ik_smart")
                                        .fields("raw", f -> f.keyword(k -> k)))
                                )
                                //字段category的会跑到这里
                                .properties("category", p -> p.keyword(k -> k))
                                //字段price会跑到这里，然后scalingFactor是缩放因子
                                .properties("price", p -> p.scaledFloat(sf -> sf.scalingFactor(100.0)))
                                .properties("stock", p -> p.integer(i -> i))
                                .properties("comment", p -> p.text(t -> t))
                                .properties("status", p -> p.integer(i -> i))
                                // 这里的format标记的是我们写入document的时候的时间格式，如果时间格式错误可能写入失败
                        )
                );
                // acknowledged 和 shardsAcknowledged 都为 true 才算完全成功
                log.info("ack={}, shardsAck={}", response.acknowledged(), response.shardsAcknowledged());

            }else{
                log.info("product_index索引已存在");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
