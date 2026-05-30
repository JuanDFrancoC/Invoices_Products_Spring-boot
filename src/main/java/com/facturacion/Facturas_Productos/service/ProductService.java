package com.facturacion.Facturas_Productos.service;

import com.facturacion.Facturas_Productos.pojo.Customers;
import com.facturacion.Facturas_Productos.pojo.Products;

import java.util.List;
import java.util.Optional;

public interface ProductService {

        //Devuelve una Lista en un array o un array vacio
        List<Products> getAllProducts();

        //Devuelve una producto o Vacio
        Optional<Products> getProductById( Long idProduct);

        //Este devuelve el objeto directamente sin envoltura o en este caso sin Array []
        Products saveProduct(Products products);

        Products updateProduct(Long idProduct, Products products);

        void deleteProduct(Long idProduct);
}
