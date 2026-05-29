package com.facturacion.Facturas_Productos.pojo;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Invocies")
@NoArgsConstructor
@AllArgsConstructor
@Getter // Genera automáticamente los métodos get de los atributos
@Setter // Genera automáticamente los métodos set de los atributos
public class Invoices {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    //Muchas Facturas Pueden pertenecer a un solo Cliente
    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false) // Crea la FK customer_id y obliga a que la factura tenga cliente
    private Customers customers;

    // Fecha en que se crea la factura
    @Column(name = "invoice_date")
    private LocalDateTime invoiceDate;


    // Total de la factura
    private BigDecimal total;

    // Estado de la factura, por ejemplo: CREATED, PAID, CANCELLED
    private String status;

}
