

package org.arihans.ecom.model;

import java.time.LocalDate;

public class Invoice {

    private Long invoiceNo;
    private LocalDate invoiceDate;
    private Long customerId;
    private String note;

    public Invoice() {
    }

    public Invoice(Long invoiceNo, LocalDate invoiceDate,
                   Long customerId, String note) {
        this.invoiceNo = invoiceNo;
        this.invoiceDate = invoiceDate;
        this.customerId = customerId;
        this.note = note;
    }

    public Long getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(Long invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(LocalDate invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
