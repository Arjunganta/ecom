package org.arihans.ecom.exception;

import org.arihans.ecom.model.Product;

public class ProductNotFoundException extends RuntimeException{

    public ProductNotFoundException(String message){
        super(message);
    }
}
