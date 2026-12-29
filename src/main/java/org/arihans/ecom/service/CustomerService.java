package org.arihans.ecom.service;

import org.arihans.audit.Audit;
import org.arihans.ecom.model.Customer;
import org.arihans.ecom.model.LoginResponseDTO;
import org.arihans.ecom.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public CustomerService(@Autowired CustomerRepository customerRepository, @Autowired  PasswordEncoder passwordEncoder, @Autowired JwtService jwtService){
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Audit
    public Long registerCustomer(Customer customer){
        System.out.println("Registering customer = " + customer.getName());
       String hashedPassword = passwordEncoder.encode(customer.getPassword());
       customer.setPassword(hashedPassword);
       return  customerRepository.save(customer);
    }

    public LoginResponseDTO login(Customer request){
      Customer response =  customerRepository.findEmail(request);

      if(passwordEncoder.matches( request.getPassword(),response.getPassword())){
      String jwtToken =jwtService.generateToken(response.getCustomerId(),response.getEmail());
          return new LoginResponseDTO(response.getName(),response.getEmail(),"Login successful",jwtToken);
      }
       return new LoginResponseDTO(response.getName(),response.getEmail(),"Login failed",null);





    }
}
