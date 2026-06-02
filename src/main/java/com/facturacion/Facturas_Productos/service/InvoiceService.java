package com.facturacion.Facturas_Productos.service;

import com.facturacion.Facturas_Productos.dto.InvoiceRequestDTO;
import com.facturacion.Facturas_Productos.pojo.Invoice;

import java.util.List;

public interface InvoiceService {

    // Recibe los datos mínimos enviados desde Postman
    // y crea internamente la factura completa
    Invoice guardarFactura(InvoiceRequestDTO solicitudFactura);

    // Devuelve todas las facturas guardadas en la base de datos
    List<Invoice> obtenerTodasLasFacturas();

    // Cancela una factura y devuelve al stock los productos comprados
    Invoice cancelarFactura(Long idFactura);
}
