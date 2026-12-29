package org.arihans.ecom.repository;

import org.arihans.ecom.exception.InvalidProductIdException;
import org.arihans.ecom.exception.ProductNotFoundException;
import org.arihans.ecom.exception.ProductSaveException;
import org.arihans.ecom.model.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Objects;

@Repository
public class ProductRepository {

    private final JdbcTemplate jdbcTemplate;
    private static final Logger logger = LoggerFactory.getLogger(ProductRepository.class);

    public ProductRepository(@Autowired JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Product findByInd(Long id) throws InvalidProductIdException{
        Objects.requireNonNull(id);
        if(id<0){
            throw new InvalidProductIdException("Please provide valid product ID");
        }
        Product product;
        try {
            product = jdbcTemplate.queryForObject("select * from products where product_id=?", new RowMapper<Product>() {
                @Override
                public Product mapRow(ResultSet rs, int rowNum) throws SQLException {
                    Product product = new Product();
                    product.setProductId(rs.getLong("product_id"));
                    product.setCategoryId(rs.getLong("category_id"));
                    product.setName(rs.getString("name"));
                    product.setPrice(rs.getBigDecimal("price"));
                    product.setStock(rs.getInt("stock"));
                    return product;
                }
            }, id);
            Objects.requireNonNull(product);
            return product;
        } catch (DataAccessException dataAccessException) {
            throw new ProductNotFoundException("Product with " + id + " is not found");
        }
    }

    public String save(Product product) {
        try {
            int insertedRows = jdbcTemplate.update("insert into products(category_id,name,price,stock) values(?,?,?,?)",
                    product.getCategoryId(), product.getName(), product.getPrice(), product.getStock());
        } catch (DataIntegrityViolationException dve) {
            logger.error("Error while adding product " + dve.getMessage());
            throw dve;
        }
        return "Product saved successfully";
    }

    public void updateStock() {

    }

    public List<Product> findAll() {
        List<Product> products;
        try {
            products = jdbcTemplate.query("select * from products", new RowMapper<Product>() {
                @Override
                public Product mapRow(ResultSet rs, int rowNum) throws SQLException {
                    Product product = new Product();
                    product.setCategoryId(rs.getLong("category_id"));
                    product.setProductId(rs.getLong("product_id"));
                    product.setName(rs.getString("name"));
                    product.setPrice(rs.getBigDecimal("price"));
                    product.setStock(rs.getInt("stock"));
                    return product;
                }
            });
            return products;
        } catch (DataAccessException dataAccessException) {
            logger.error("Error while fetching products {}", dataAccessException.getClass().getName());
            throw dataAccessException;

        }
    }

    public void updateQuantity(long productId,long purchasedQuantity) {
        int rowsAffected =   jdbcTemplate.update("update products set stock=stock-? where product_id=? AND stock>=?",
                   purchasedQuantity,productId,purchasedQuantity);
        if(rowsAffected == 0){
            throw new RuntimeException("Insufficient stock or product not found.");
        }
    }

    public void restoreQuantity(long productId, long quantity) {
        jdbcTemplate.update("update products set stock = stock + ? where product_id = ?",
                quantity, productId);
    }

}
