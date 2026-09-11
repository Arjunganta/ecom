package org.arihans.ecom.exception;

import org.arihans.ecom.service.ProductService;

public class ProductSaveException extends RuntimeException{

    public ProductSaveException(String message){
        super(message);
    }
}
