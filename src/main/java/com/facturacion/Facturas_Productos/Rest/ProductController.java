package com.facturacion.Facturas_Productos.Rest;

import com.facturacion.Facturas_Productos.costantes.Invoices_constant;
import com.facturacion.Facturas_Productos.pojo.Products;
import com.facturacion.Facturas_Productos.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/save")
    public ResponseEntity<?> guardarProductos(@RequestBody Products ObjetoProducto){
        try{
            Products saveExitoso = productService.saveProduct(ObjetoProducto);
            return ResponseEntity.status(HttpStatus.CREATED).body(saveExitoso);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Invoices_constant.SOMETHING_WENT_WRONG);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> listarProductos(){
        try {
            return ResponseEntity.ok(productService.getAllProducts());
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/put/{idProduct}")
    public ResponseEntity<?> actualizarProducto(@PathVariable Long idProduct, @RequestBody Products products){
        try{
            if (!productService.getProductById(idProduct).isPresent()){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Invoices_constant.NO_FOUND_PRODUCT);
            }
            Products updateExito = productService.updateProduct(idProduct, products);
            return ResponseEntity.ok(updateExito);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Invoices_constant.SOMETHING_WENT_WRONG);
        }
    }

    @DeleteMapping("delete/{idProduct}")
    public ResponseEntity<?> eliminarProducto(@PathVariable Long idProduct){
        try{
            if (!productService.getProductById(idProduct).isPresent()){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Invoices_constant.NO_FOUND_PRODUCT);
            }
            productService.deleteProduct(idProduct);
            return ResponseEntity.ok("El Producto con Id " + idProduct +" fue Eliminado con Exito!!");
        }catch (Exception e){
            return ResponseEntity.internalServerError().body(Invoices_constant.ERROR_DELETE);
        }
    }

}
