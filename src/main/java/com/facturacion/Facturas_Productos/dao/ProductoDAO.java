package com.facturacion.Facturas_Productos.dao;

import com.facturacion.Facturas_Productos.pojo.Products;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoDAO extends JpaRepository <Products, Long> {
}
