package com.facturacion.Facturas_Productos.dao;

import com.facturacion.Facturas_Productos.pojo.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceDAO extends JpaRepository<Invoice, Long> {
}
