package org.arihans.ecom.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Arrays;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
   private Long productId;
   private Long categoryId;
   private String name;
   private BigDecimal price;
   private Integer stock;

}
