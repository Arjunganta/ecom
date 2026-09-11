package org.arihans.ecom.repository;

import org.arihans.ecom.model.Category;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCallback;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class CategoryRepository {

    private final JdbcTemplate jdbcTemplate;
    private static final Logger logger = LoggerFactory.getLogger(CategoryRepository.class);

    public CategoryRepository(@Autowired JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Category> findAll() {
        List<Category> categoryList;
        try {
            categoryList = jdbcTemplate.query("select * from categories", new RowMapper<Category>() {
                @Override
                public Category mapRow(ResultSet rs, int rowNum) throws SQLException {
                    Category category = new Category();
                    category.setCategoryId(rs.getLong("category_id"));
                    category.setName(rs.getString("name"));
                    return category;
                }
            });
            return categoryList;
        } catch (DataAccessException dataAccessException) {
            logger.error("Error while retrieving categories", dataAccessException.getMessage());
            throw dataAccessException;
        }

    }

    public String save(Category category){
       try {
           int insertedRows = jdbcTemplate.update("insert into categories (category_id,name) values(?,?)",
                   category.getCategoryId(), category.getName()
           );
       }
       catch(DataIntegrityViolationException dataIntegrityViolationException){
           logger.error("Error while inserting category ",dataIntegrityViolationException.getMessage());
           throw dataIntegrityViolationException;
       }
       return "Category inserted successfully";

    }

}