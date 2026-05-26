package com.facturacion.Facturas_Productos.Rest;

import com.facturacion.Facturas_Productos.pojo.Customers;
import com.facturacion.Facturas_Productos.service.CustomerService;
import jakarta.persistence.PostUpdate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.facturacion.Facturas_Productos.costantes.Invoices_constant;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;//Inyecsion de Dependencias, por que no tengo que instaciar

    @PostMapping("/save")
    public ResponseEntity<?> registrarCustomer(@RequestBody Customers objetoCustomers) {
        try {
            Customers customerSave = customerService.saveCustomer(objetoCustomers);
            System.out.println(customerSave);
            return ResponseEntity.status(HttpStatus.CREATED).body(customerSave);
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Invoices_constant.SOMETHING_WENT_WRONG);
        }
    }


    @GetMapping("/all")
    public ResponseEntity<List<Customers>> getAllCustomers() {
        try {
            return ResponseEntity.ok(customerService.getAllCustomers());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();//Build se usa cuando quieres devolver respuesta sin Body
        }
    }

    @DeleteMapping("/delete/{idCustomer}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Long idCustomer) {
        try {
            if (!customerService.getCustomerById(idCustomer).isPresent()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Invoices_constant.NO_FOUND_CUSTOMER);
            }

            customerService.deleteCustomer(idCustomer);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Invoices_constant.ERROR_DELETE);
        }
    }

    @PutMapping("/update/{idCustomer}")
    public ResponseEntity<?> updateCustomer(
            @PathVariable Long idCustomer,
            @RequestBody Customers customersRequest
    ) {
        try {
            if (!customerService.getCustomerById(idCustomer).isPresent()) {
                return  ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body(Invoices_constant.NO_FOUND_CUSTOMER);
            }

            Customers cutomer_Update_Ok = customerService.updateCustomer(idCustomer, customersRequest);
            return ResponseEntity.ok(cutomer_Update_Ok);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Invoices_constant.SOMETHING_WENT_WRONG);
        }


    }



}
