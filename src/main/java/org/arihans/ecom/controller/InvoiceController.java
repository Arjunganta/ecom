package org.arihans.ecom.controller;

import org.arihans.ecom.model.Invoice;
import org.arihans.ecom.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InvoiceController {

  @Autowired
    InvoiceService invoiceService;

  @GetMapping("/getInvoice")
    public ResponseEntity<Invoice> getInvoice(@RequestParam(name="id") Long id){
      Invoice response = invoiceService.getInvoice(id);
      return ResponseEntity.status(HttpStatus.FOUND).body(response);
  }
}
