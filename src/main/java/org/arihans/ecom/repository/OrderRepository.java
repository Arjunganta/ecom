package org.arihans.ecom.repository;

import org.arihans.ecom.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.Objects;

@Repository
public class OrderRepository {

    private static final Logger logger  = LoggerFactory.getLogger(OrderRepository.class);
    private final  JdbcTemplate jdbcTemplate;

    public OrderRepository(@Autowired JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public Long save(Order order){
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(new PreparedStatementCreator() {
            @Override
            public PreparedStatement createPreparedStatement(Connection con) throws SQLException {
                PreparedStatement ps = con.prepareStatement("insert into orders(customer_id,address_id,order_date,total_amount,status) values(?,?,?,?,?)",Statement.RETURN_GENERATED_KEYS);
                ps.setLong(1,order.getCustomerId());
                ps.setLong(2, order.getAddressId());
                ps.setTimestamp(3, Timestamp.valueOf(order.getOrderDate()));
                ps.setBigDecimal(4,order.getTotalAmount());
                ps.setString(5,order.getStatus());
                return ps;

            }
        },keyHolder);
        return Objects.requireNonNull(keyHolder.getKey()).longValue();
    }

    public void updateStatus(long orderId, String status) {
        jdbcTemplate.update("update orders set status = ? where order_id = ?", status, orderId);
    }
}
