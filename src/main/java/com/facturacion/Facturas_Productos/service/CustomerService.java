package com.facturacion.Facturas_Productos.service;

import com.facturacion.Facturas_Productos.pojo.Customers;

import java.util.List;
import java.util.Optional;

public interface CustomerService {

    List<Customers> getAllCustomers();

    Optional<Customers> getCustomerById(Long idCustomer);

    Customers saveCustomer(Customers objetoCustomers);

    void deleteCustomer(Long idCustomer);
}
