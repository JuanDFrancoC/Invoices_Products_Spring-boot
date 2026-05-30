package com.facturacion.Facturas_Productos.pojo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "products")
public class Products {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id_Product")
    private Long idProducts;

    @Column(name = "Name_Product")
    private String nameProduct;

    @Column(name = "Price_Product")
    private BigDecimal price;

    @Column(name = "Stock_Product")
    private Long stock;

    @Column(name = "Acirve_Product")
    private boolean active;

}
