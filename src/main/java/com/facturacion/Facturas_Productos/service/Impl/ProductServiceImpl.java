package com.facturacion.Facturas_Productos.service.Impl;

import com.facturacion.Facturas_Productos.dao.ProductoDAO;
import com.facturacion.Facturas_Productos.pojo.Products;
import com.facturacion.Facturas_Productos.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class ProductServiceImpl implements ProductService {

    private final ProductoDAO productoDAO;

    public ProductServiceImpl(ProductoDAO productoDAO){
        this.productoDAO = productoDAO;
    }

    @Override
    public List<Products> getAllProducts(){
        return productoDAO.findAll();
    }

    @Override
    public Optional<Products> getProductById(Long idProduct){
        return productoDAO.findById(idProduct);
    }

    @Override
   public Products saveProduct(Products product){
        return productoDAO.save(product);
   }

   public Products updateProduct(Long idProduct, Products productsUpdate){
        Products productExiste = productoDAO.findById(idProduct)
                .orElseThrow(()-> new RuntimeException("no encontrado"));

        productExiste.setNameProduct(productsUpdate.getNameProduct());
        productExiste.setPrice(productsUpdate.getPrice());
        productExiste.setStock(productsUpdate.getStock());
        productExiste.setActive(productsUpdate.isActive());

        return  productoDAO.save(productExiste);

   }

   @Override
   public void deleteProduct(Long idProdcutDelete){
         productoDAO.deleteById(idProdcutDelete);
   }

}
