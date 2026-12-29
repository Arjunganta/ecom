package org.arihans.ecom.repository;

import org.arihans.ecom.model.Cart;
import org.arihans.ecom.model.CartItem;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class CartRepository {

    private final JdbcTemplate jdbcTemplate;

    public CartRepository(@Autowired JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Long createCart(Long customerId) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(new PreparedStatementCreator() {
            @Override
            public PreparedStatement createPreparedStatement(Connection con) throws SQLException {
                PreparedStatement ps = con.prepareStatement("insert into cart(customer_id) values(?)", Statement.RETURN_GENERATED_KEYS);
                ps.setLong(1, customerId);
                return ps;
            }
        }, keyHolder);
        return Objects.requireNonNull(keyHolder.getKey().longValue());
    }

    public Optional<Long> fetchCart(Long customerId) {
       try {
           Cart cart = jdbcTemplate.queryForObject("select * from cart where customer_id=?", new RowMapper<Cart>() {
               @Override
               public Cart mapRow(ResultSet rs, int rowNum) throws SQLException {
                   Cart cart = new Cart();
                   cart.setCustomerId(rs.getLong("customer_id"));
                   cart.setCartId(rs.getLong("cart_id"));
                   return cart;
               }
           }, customerId);
           return Optional.ofNullable(cart.getCartId());
       }
       catch(EmptyResultDataAccessException emptyResultDataAccessException){
           return Optional.empty();
       }
    }




    /*public void saveCartItems(List<CartItem> cartItemList){
        jdbcTemplate.batchUpdate("insert into cart_items(cart_id,product_id,quantity) value(?,?,?)", new BatchPreparedStatementSetter() {
            @Override
            public void setValues(PreparedStatement ps, int i) throws SQLException {
                CartItem cartItem = cartItemList.get(i);
                ps.setLong(1,cartItem.getCartId());
                ps.setLong(2,cartItem.getProductId());
                ps.setInt(3,cartItem.getQuantity());
            }

            @Override
            public int getBatchSize() {
                return cartItemList.size();
            }
        });
    }*/

    public int addToCart(CartItem cartItem) {
     return jdbcTemplate.update("insert into cart_items(cart_id,product_id,quantity) values(?,?,?)",
                cartItem.getCartId(), cartItem.getProductId(), cartItem.getQuantity());
    }

    public List<CartItem> fetchCartItems(Long cartId){
        return jdbcTemplate.query("select * from cart_items where cart_id=?", new RowMapper<CartItem>() {
            @Override
            public CartItem mapRow(@NonNull ResultSet rs, int rowNum) throws SQLException {
                CartItem cartItem = new CartItem();
                cartItem.setCartId(rs.getLong("cart_id"));
                cartItem.setProductId(rs.getLong("product_id"));
                cartItem.setQuantity(rs.getInt("quantity"));
                return cartItem;
            }
        },cartId);

    }


}
