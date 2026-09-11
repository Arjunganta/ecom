package org.arihans.ecom.repository;

import org.arihans.ecom.model.Customer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.HierarchicalBeanFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.Objects;

@Repository
public class CustomerRepository {

    private final JdbcTemplate jdbcTemplate;
    private static final Logger logger = LoggerFactory.getLogger(CustomerRepository.class);

    public CustomerRepository(@Autowired JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public Long save(Customer customer){
       try {
           KeyHolder keyHolder = new GeneratedKeyHolder();
           jdbcTemplate.update(new PreparedStatementCreator() {
               @Override
               public PreparedStatement createPreparedStatement(Connection con) throws SQLException {
                   PreparedStatement ps = con.prepareStatement("insert into customers (name,email,password) values ( ?,?,?)", Statement.RETURN_GENERATED_KEYS);
                   ps.setString(1, customer.getName());
                   ps.setString(2, customer.getEmail());
                   ps.setString(3, customer.getPassword());
                   return ps;
               }
           }, keyHolder);

           return Objects.requireNonNull(keyHolder.getKey()).longValue();
       }
       catch(DataAccessException dataAccessException){
           logger.error("Error while registering the customer",dataAccessException);
           throw dataAccessException;
       }
    }

    public Customer findEmail(Customer customer){
       try {
           return jdbcTemplate.queryForObject("select * from customers where email = ?", new RowMapper<Customer>() {
               @Override
               public Customer mapRow(ResultSet rs, int rowNum) throws SQLException {
                   Customer customer = new Customer();
                   customer.setCustomerId(rs.getLong("customer_id"));
                   customer.setName(rs.getString("name"));
                   customer.setEmail(rs.getString("email"));
                   customer.setPassword(rs.getString("password"));
                   return customer;
               }
           },customer.getEmail());
       }
       catch(DataAccessException dataAccessException){
           logger.error("Unable to find customer with given email ",dataAccessException);
           throw dataAccessException;
       }
    }

}
