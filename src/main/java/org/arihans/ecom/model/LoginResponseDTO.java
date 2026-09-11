package org.arihans.ecom.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponseDTO {

   private String name;
   private String email;
   private String message;
   private String token;
}
