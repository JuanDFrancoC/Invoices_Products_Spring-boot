package com.facturacion.Facturas_Productos.dao;

import com.facturacion.Facturas_Productos.pojo.InvoiceDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceDetailDAO extends JpaRepository<InvoiceDetail, Long> {
}
