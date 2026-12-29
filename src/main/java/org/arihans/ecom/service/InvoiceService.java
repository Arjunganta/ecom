package org.arihans.ecom.service;

import org.arihans.ecom.model.Invoice;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;

@Service
public class InvoiceService {

    private final JdbcTemplate jdbcTemplate;
    private static final Logger logger = LoggerFactory.getLogger(InvoiceService.class);

    public InvoiceService(@Autowired JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }
    
    public Invoice getInvoice(Long id){
        Invoice invoice = null;
      try{
          jdbcTemplate.queryForObject("select * from invoices where invoice_no=?", new RowMapper<Invoice>() {
              @Override
              public Invoice mapRow(ResultSet rs, int rowNum) throws SQLException {
                  Invoice invoice = new Invoice();
                  invoice.setCustomerId(rs.getLong("customer_id"));
                  return invoice;
              }
          },id);
          
          return invoice;
      }
      
      catch(DataAccessException dataAccessException){
          logger.error("Invoice not found");
          throw dataAccessException;
      }
       
    }
}
