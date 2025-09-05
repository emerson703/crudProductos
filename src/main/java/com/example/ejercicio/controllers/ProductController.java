package com.example.ejercicio.controllers;

import com.example.ejercicio.repository.Product;
import com.example.ejercicio.services.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }
    // Listar Productos
    @GetMapping
    public List<Product> obtenerProducto(){
        return productService.ListarProducto();
    }
    //Guardar Producto
    @PostMapping
    public Product crearProduct(@RequestBody Product product){
        return productService.guardarProducto(product);
    }
    // Buscar por ID
    @GetMapping("/{id}")
    public Product buscarId(@PathVariable Long id){
        return productService.obtenerPorId(id)
                .orElseThrow(()-> new RuntimeException("Producto no encontrado"+id));
    }
    // Actualizar Producto
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product){
        return productService.actualizarProducto(id, product);
    }
    //Eliminar Producto
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id){
        productService.eliminarProducto(id);
        return "Producto con Id"+id+" eliminado correctamente";
    }
    //controlador de consultas simples
    @GetMapping("/buscar/{nombre}")
    public List<Product> buscarPorNombre(@PathVariable String nombre){
        return productService.ListarPorNomnbre(nombre);
    }
    @GetMapping("/precio/{precio}")
    public List<Product> ListarPrecioMayor(@PathVariable double precio){
        return productService.ListarPorPrecioMayor(precio);
    }

}
