package com.facturacion.Facturas_Productos.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // En DTO sí es práctico usar @Data porque no hay relaciones JPA
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceItemRequestDTO {

    @NotNull // El ID del producto es obligatorio
    private Long productId;

    @NotNull // La cantidad es obligatoria
    @Positive // La cantidad debe ser mayor que cero
    private Integer quantity;
}