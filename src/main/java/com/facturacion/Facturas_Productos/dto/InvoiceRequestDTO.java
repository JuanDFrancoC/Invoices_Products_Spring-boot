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

/*

Los DTO sirven para simplificar y controlar los datos que recibe o devuelve una API.

Por ejemplo, al crear una factura, el frontend o Postman solo envía el ID del cliente, los IDs de los productos y las cantidades.
 Luego, el backend usa esos datos para buscar la información real en la base de datos, validar el stock, obtener los precios,
  calcular el total y guardar la factura.

Entidad = representa cómo se guardan los datos en la base de datos.
DTO = representa los datos mínimos que entran o salen de la API.


 */