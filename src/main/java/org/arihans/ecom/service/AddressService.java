package org.arihans.ecom.service;

import org.arihans.ecom.model.Adressess;
import org.arihans.ecom.repository.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AddressService {


    private final AddressRepository addressRepository;

    public AddressService(@Autowired AddressRepository
                                  addressRepository, @Autowired JwtService jwtService){
        this.addressRepository = addressRepository;

    }

    public String addAddress(Adressess address){

      return   addressRepository.save(address);
    }
}
