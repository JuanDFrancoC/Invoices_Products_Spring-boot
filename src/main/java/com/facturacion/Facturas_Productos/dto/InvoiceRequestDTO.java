package com.facturacion.Facturas_Productos.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data // Genera getters y setters; es seguro usarlo en este DTO simple
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceRequestDTO {

    @NotNull // La factura debe tener un cliente
    private Long customerId;

    @NotEmpty // La factura debe tener al menos un producto
    @Valid // Activa las validaciones de cada producto de la lista
    private List<InvoiceItemRequestDTO> items;
}