package com.facturacion.Facturas_Productos.dao;

import com.facturacion.Facturas_Productos.pojo.Customers;
import org.springframework.data.jpa.repository.JpaRepository;

/*
¿Por qué se pasa Customers(Entidad)?
Porque Spring necesita saber qué entidad va a persistir, buscar, actualizar o eliminar.
¿Por qué se pasa Long?
Porque Long es el tipo de dato del campo marcado con @Id en la entidad.
 */
public interface CustomerDAO extends JpaRepository <Customers, Long> {
}
