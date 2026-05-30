
package com.facturacion.Facturas_Productos.pojo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity // Indica que esta clase representa una tabla de la BD
@Table(name = "invoice_details")
@NoArgsConstructor // Constructor vacío necesario para JPA
@AllArgsConstructor // Constructor con todos los atributos
@Getter // Genera automáticamente los métodos get
@Setter // Genera automáticamente los métodos set
public class InvoiceDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Muchos detalles pueden pertenecer a una misma factura
    @ManyToOne
    @JoinColumn(name = "invoice_id", nullable = false)
    private Invoice invoice;

    // Muchos detalles pueden tener el mismo producto
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Products product;

    @Column(nullable = false)
    private int quantity;

    // BigDecimal es más seguro que float para manejar dinero
    @Column(name = "unit_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal unitPrice;

    // Resultado de unitPrice * quantity
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal;
}
