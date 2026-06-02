package com.facturacion.Facturas_Productos.dao;

import com.facturacion.Facturas_Productos.pojo.Invoice;
import com.facturacion.Facturas_Productos.pojo.InvoiceDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InvoiceDetailDAO extends JpaRepository<InvoiceDetail, Long> {

    // Busca todos los productos que pertenecen a una factura específica
    List<InvoiceDetail> findByInvoice(Invoice factura);
}
