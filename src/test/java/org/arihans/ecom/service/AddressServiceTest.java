package org.arihans.ecom.service;

import org.arihans.ecom.model.Adressess;
import org.arihans.ecom.repository.AddressRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
@ExtendWith(MockitoExtension.class)
public class AddressServiceTest {

    @Mock
    AddressRepository addressRepository;

    @InjectMocks
    AddressService addressService;

    @Test
    void shouldAddAddress(){
        Adressess address = new Adressess();
        address.setCustomerId(3434);
        address.setCity("Pune");
        address.setLine1("ABC Line");
        address.setPinCode("507166");
        address.setState("Maharashtra");

        addressService.addAddress(address);
        verify(addressRepository).save(address);
    }
}
