package com.design.parkinglot.controller;


import com.design.parkinglot.dto.CreateInvoiceRequest;
import com.design.parkinglot.models.Invoice;
import com.design.parkinglot.service.InvoiceService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/invoice")
@AllArgsConstructor
public class InvoiceController {

    private InvoiceService invoiceService;

    public Invoice createInvoice(CreateInvoiceRequest invoiceRequest) {
        return invoiceService.createInvoice(invoiceRequest);

    }


}
