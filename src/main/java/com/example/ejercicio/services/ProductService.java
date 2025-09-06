package com.example.ejercicio.services;

import com.example.ejercicio.repository.Product;
import com.example.ejercicio.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }
    // Listar Producto
    public List<Product> ListarProducto(){
        return productRepository.findAll();
    }
    // Guardar Producto
    public Product guardarProducto(Product product){
        return productRepository.save(product);
    }
    // Buscar producto por ID
    public Optional<Product> obtenerPorId(Long id){
        return productRepository.findById(id);
    }

    // Actualizar producto
    public Product actualizarProducto(Long id, Product product){
        return productRepository.findById(id).map(p -> {
            p.setNombre(product.getNombre());
            p.setPrecio(product.getPrecio());
            return productRepository.save(p);
        }).orElseThrow(() -> new RuntimeException("Producto no encontrado con id " + id));
    }

    // Eliminar producto
    public void eliminarProducto(Long id){
        if(!productRepository.existsById(id)){
            throw new RuntimeException("Producto no encontrado con id " + id);
        }
        productRepository.deleteById(id);
    }
    //Consultas simples
    //consulta para buscar producto por nombre
    public List<Product> ListarPorNomnbre(String nombre){
        return productRepository.findByNombre(nombre);
    }
    public List<Product> ListarPorPrecioMayor(double precio){
        return productRepository.findByPrecioGreaterThan(precio);
    }

    public List<Product> getProductFilterByName(String nombre){
        List<Product> lstProduct = this.productRepository.buscarPorName(nombre);
        return lstProduct;
    }



    public String getOneProductOnly(Long id) {
        Optional<Product> p = productRepository.findById(id);
        String nombre = p.get().getNombre();
        return nombre;
    }

}
