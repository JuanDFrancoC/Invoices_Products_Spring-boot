package com.facturacion.Facturas_Productos.service.Impl;

import com.facturacion.Facturas_Productos.dao.CustomerDAO;
import com.facturacion.Facturas_Productos.dao.InvoiceDAO;
import com.facturacion.Facturas_Productos.dao.InvoiceDetailDAO;
import com.facturacion.Facturas_Productos.dao.ProductoDAO;
import com.facturacion.Facturas_Productos.dto.InvoiceItemRequestDTO;
import com.facturacion.Facturas_Productos.dto.InvoiceRequestDTO;
import com.facturacion.Facturas_Productos.pojo.Customers;
import com.facturacion.Facturas_Productos.pojo.Invoice;
import com.facturacion.Facturas_Productos.pojo.InvoiceDetail;
import com.facturacion.Facturas_Productos.pojo.Products;
import com.facturacion.Facturas_Productos.service.InvoiceService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceDAO invoiceDAO;
    private final InvoiceDetailDAO invoiceDetailDAO;
    private final CustomerDAO customerDAO;
    private final ProductoDAO productDAO;

    public InvoiceServiceImpl(
            InvoiceDAO invoiceDAO,
            InvoiceDetailDAO invoiceDetailDAO,
            CustomerDAO customerDAO,
            ProductoDAO productDAO
    ) {
        this.invoiceDAO = invoiceDAO;
        this.invoiceDetailDAO = invoiceDetailDAO;
        this.customerDAO = customerDAO;
        this.productDAO = productDAO;
    }

    @Override
    @Transactional
    public Invoice guardarFactura(InvoiceRequestDTO solicitudFactura) {

        // 1. Busca en la base de datos el cliente enviado desde Postman
        Customers clienteEncontrado = customerDAO
                .findById(solicitudFactura.getCustomerId())
                .orElseThrow(() -> new RuntimeException("El cliente no existe"));

        // 2. Crea inicialmente la factura con sus datos generales
        Invoice facturaNueva = new Invoice();
        facturaNueva.setCustomers(clienteEncontrado);
        facturaNueva.setInvoiceDate(LocalDateTime.now());
        facturaNueva.setStatus("CREATED");
        facturaNueva.setTotal(BigDecimal.ZERO);

        // 3. Guarda inicialmente la factura para que la base de datos genere su ID
        Invoice facturaGuardada = invoiceDAO.save(facturaNueva);

        BigDecimal totalFactura = BigDecimal.ZERO;

        // 4. Recorre uno por uno los productos enviados desde Postman
        for (InvoiceItemRequestDTO productoSolicitado : solicitudFactura.getItems()) {

            // 5. Busca el producto real en la base de datos usando su ID
            Products productoEncontrado = productDAO
                    .findById(productoSolicitado.getProductId())
                    .orElseThrow(() -> new RuntimeException("El producto no existe"));

            Integer cantidadSolicitada = productoSolicitado.getQuantity();

            // 6. Revisa que existan suficientes unidades disponibles
            if (productoEncontrado.getStock() < cantidadSolicitada) {
                throw new RuntimeException(
                        "No hay suficiente stock para el producto: "
                                + productoEncontrado.getNameProduct()
                );
            }

            // 7. Calcula el subtotal de este producto: precio × cantidad
            BigDecimal subtotalProducto = productoEncontrado
                    .getPrice()
                    .multiply(BigDecimal.valueOf(cantidadSolicitada));

            // 8. Crea el detalle que relaciona la factura con este producto
            InvoiceDetail detalleFactura = new InvoiceDetail();
            detalleFactura.setInvoice(facturaGuardada);
            detalleFactura.setProduct(productoEncontrado);
            detalleFactura.setQuantity(cantidadSolicitada);
            detalleFactura.setUnitPrice(productoEncontrado.getPrice());
            detalleFactura.setSubtotal(subtotalProducto);

            invoiceDetailDAO.save(detalleFactura);

            // 9. Descuenta del inventario las unidades compradas
            Integer stockActualizado = Math.toIntExact(productoEncontrado.getStock() - cantidadSolicitada);
            productoEncontrado.setStock(Long.valueOf(stockActualizado));

            productDAO.save(productoEncontrado);

            // 10. Suma el subtotal de este producto al total de la factura
            totalFactura = totalFactura.add(subtotalProducto);
        }

        // 11. Guarda el valor total definitivo
        facturaGuardada.setTotal(totalFactura);

        return invoiceDAO.save(facturaGuardada);
    }

    @Override
    public List<Invoice> obtenerTodasLasFacturas() {

        return invoiceDAO.findAll(); // Busca y devuelve todas las facturas guardadas en la base de datos
    }


    @Override
    @Transactional
    public Invoice cancelarFactura(Long idFactura) {

        // 1. Busca la factura que se quiere cancelar
        Invoice facturaEncontrada = invoiceDAO
                .findById(idFactura)
                .orElseThrow(() -> new RuntimeException("La factura no existe"));

        // 2. Evita cancelar dos veces la misma factura
        // porque el stock se devolvería más de una vez
        if ("CANCELLED".equals(facturaEncontrada.getStatus())) {
            throw new RuntimeException("La factura ya se encuentra cancelada");
        }

        // 3. Busca todos los productos comprados en esa factura
        List<InvoiceDetail> detallesFactura =
                invoiceDetailDAO.findByInvoice(facturaEncontrada);

        // 4. Recorre los detalles y devuelve cada cantidad al inventario
        for (InvoiceDetail detalleFactura : detallesFactura) {

            Products productoEncontrado = detalleFactura.getProduct();

            Integer stockActualizado =
                    Math.toIntExact(productoEncontrado.getStock() + detalleFactura.getQuantity());

            productoEncontrado.setStock(Long.valueOf(stockActualizado));

            productDAO.save(productoEncontrado);
        }

        // 5. La factura no se elimina: cambia su estado
        facturaEncontrada.setStatus("CANCELLED");

        return invoiceDAO.save(facturaEncontrada);
    }
}