package org.arihans.ecom.repository;

import org.arihans.ecom.model.Adressess;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AddressRepository {

    private final JdbcTemplate jdbcTemplate;
    private static final Logger logger = LoggerFactory.getLogger(AddressRepository.class);

    public AddressRepository(@Autowired JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public String save(Adressess adressess){
      try {
          int insertedRows = jdbcTemplate.update("insert into addresses(customer_id,line1,city,state,pincode) values(?,?,?,?,?)",
                  adressess.getCustomerId(), adressess.getLine1(), adressess.getCity(), adressess.getState(), adressess.getPinCode());
          return "Address inserted successfully";
      }
       catch(DataAccessException dataAccessException){
          logger.error("Error while adding address",dataAccessException);
          throw dataAccessException;
       }

    }

}
