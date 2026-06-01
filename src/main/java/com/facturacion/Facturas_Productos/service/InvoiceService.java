package com.facturacion.Facturas_Productos.service;

import com.facturacion.Facturas_Productos.dto.InvoiceRequestDTO;
import com.facturacion.Facturas_Productos.pojo.Invoice;

public interface InvoiceService {
    Invoice guardarFactura(InvoiceRequestDTO solicitudFactura);
}
