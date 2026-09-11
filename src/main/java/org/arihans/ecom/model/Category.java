package org.arihans.ecom.model;

import lombok.*;
import org.springframework.web.bind.annotation.GetMapping;

@Data
public class Category {

    private Long categoryId;
    private String name;

}
