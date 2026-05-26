package com.facturacion.Facturas_Productos.service.Impl;

import com.facturacion.Facturas_Productos.dao.CustomerDAO;
import com.facturacion.Facturas_Productos.pojo.Customers;
import com.facturacion.Facturas_Productos.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerDAO customerDAO;

    public CustomerServiceImpl(CustomerDAO customerDAO){
        this.customerDAO = customerDAO;
    }

    @Override
    public List<Customers> getAllCustomers(){
        return customerDAO.findAll();
    }

    @Override
    public Optional<Customers> getCustomerById(Long idCustomerGet){
        return  customerDAO.findById(idCustomerGet);
    }

    @Override
    public Customers saveCustomer(Customers customersSave){
        return customerDAO.save(customersSave);
    }

    @Override
    public Customers updateCustomer(Long idCustomer, Customers customerUpdate) {

        // Busca el cliente en la BD por su ID
        Customers customerExist = customerDAO.findById(idCustomer)
                // Si no existe, lanza un error
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        // Actualiza el nombre del cliente existente
        customerExist.setName(customerUpdate.getName());

        // Actualiza el email del cliente existente
        customerExist.setEmail(customerUpdate.getEmail());

        // Actualiza el teléfono del cliente existente
        customerExist.setPhone(customerUpdate.getPhone());

        // Guarda los cambios en la BD
        return customerDAO.save(customerExist);
    }



    @Override
    public void  deleteCustomer(Long idCustomerDelete){
        customerDAO.deleteById(idCustomerDelete);
    }

}
