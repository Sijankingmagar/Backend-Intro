package com.clinic.clinic_manager.Controller;

import com.clinic.clinic_manager.InvoiceRepository;
import com.clinic.clinic_manager.entity.Invoice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoices")
@CrossOrigin(origins="*")
public class InvoiceController {
    @Autowired
    private InvoiceRepository invoiceRepository;

    @GetMapping
    public List<Invoice> getInvoice(){
        return invoiceRepository.findAll();
    }

    @PutMapping("/{id}/pay")
    public Invoice markAsPaid(@PathVariable Long id){
        Invoice invoice = invoiceRepository.findById(id).get();
        invoice.setPaymentStatus("PAID");
        return invoiceRepository.save(invoice);
    }
}
