package com.facturacion.Facturas_Productos.pojo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "customers")
public class Customers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "Name Customer")
    private String name;

    @Column(name = "Email Customer")
    private String email;

    @Column(name = "Phone")
    private String phone;


}
