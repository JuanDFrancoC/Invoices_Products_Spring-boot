package com.facturacion.Facturas_Productos.Rest;

import com.facturacion.Facturas_Productos.pojo.Customers;
import com.facturacion.Facturas_Productos.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private  CustomerService customerService;

    @PostMapping("/save")
    public ResponseEntity<Customers> registrarCustomer(@RequestBody Customers objetoCustomers){
        try {
            Customers customerSalve = customerService.saveCustomer(objetoCustomers);
            return ResponseEntity.status(HttpStatus.CREATED).body(customerSalve);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    /*


        @GetMapping("/all")
        public ResponseEntity<List<Customers>> getAllCustomers() {
            return ResponseEntity.ok(customerService.getAllCustomers());
        }

        @GetMapping("/{idCustomer}")
        public ResponseEntity<Customers> getCustomerById(@PathVariable Long idCustomer) {
            return customerService.getCustomerById(idCustomer)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        }

        @PostMapping("/save")
        public ResponseEntity<Customers> registrarCustomer(@RequestBody Customers customers) {
            Customers customerSaved = customerService.saveCustomer(customers);
            return ResponseEntity.status(HttpStatus.CREATED).body(customerSaved);
        }

        @DeleteMapping("/delete/{idCustomer}")
        public ResponseEntity<Void> deleteCustomer(@PathVariable Long idCustomer) {
            if (!customerService.getCustomerById(idCustomer).isPresent()) {
                return ResponseEntity.notFound().build();
            }

            customerService.deleteCustomer(idCustomer);
            return ResponseEntity.noContent().build();
        }
    }
     */


}
