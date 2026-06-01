package com.facturacion.Facturas_Productos.Rest;

import com.facturacion.Facturas_Productos.costantes.Invoices_constant;
import com.facturacion.Facturas_Productos.dto.InvoiceRequestDTO;
import com.facturacion.Facturas_Productos.pojo.Invoice;
import com.facturacion.Facturas_Productos.service.InvoiceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/invoice")
public class InvoiceController {

    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    // Recibe desde Postman los datos mínimos necesarios para crear la factura
    @PostMapping("/save")
    public ResponseEntity<?> guardarFactura(@Valid @RequestBody InvoiceRequestDTO solicitudFactura) {
        try{
            Invoice facturaGuardada = invoiceService.guardarFactura(solicitudFactura);
            return new ResponseEntity<>(facturaGuardada, HttpStatus.CREATED);
        }catch (Exception e){
            return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Invoices_constant.SOMETHING_WENT_WRONG);
        }
    }
}