package com.example.demo.infrastructure.es.document;

import lombok.Data;
import lombok.experimental.FieldNameConstants;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@FieldNameConstants
public class ProductDocument {
    private Long id;
    private String name;
    private String category;
    private BigDecimal price;
    private Integer stock;
    private String comment;
    private Integer status;
}
