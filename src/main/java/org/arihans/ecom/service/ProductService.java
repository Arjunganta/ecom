package org.arihans.ecom.service;

import org.arihans.ecom.exception.InvalidProductIdException;
import org.arihans.ecom.model.Product;
import org.arihans.ecom.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final  ProductRepository productRepository;

    public ProductService(@Autowired ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public Product getProduct(Long id){
        try {
            return productRepository.findByInd(id);
        }
        catch(InvalidProductIdException ipe){
            System.err.println("Invalid product ID" + ipe.getLocalizedMessage());
            }
        return null;
    }


    public String addProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    public void updateProductQuantity(long productId,long purchasedQuantity){

        productRepository.updateQuantity(productId,purchasedQuantity);
    }

    public void restoreProductQuantity(long productId, long quantity) {
        productRepository.restoreQuantity(productId, quantity); // use your repository's name
    }

}
