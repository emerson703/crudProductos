package com.example.ejercicio.controllers;

import com.example.ejercicio.exception.BadRequestException;
import com.example.ejercicio.repository.Product;
import com.example.ejercicio.services.ProductService;
import org.springframework.http.ResponseEntity;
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


    @GetMapping("/cookies")
    public String getOneCokie(@CookieValue(value = "user-token",defaultValue = "desconocido") String token){
        return "El valor del cooki es"+token;
    }

    @GetMapping("/multiHeader")
    public String getMultiHeader(
        @RequestHeader(value = "User-Agent", defaultValue = "es-Pe")String useAgent,
        @RequestHeader(value = "Accept-Languaje", defaultValue = "fr-default") String language
    ){
        return "El valor del cokie es |" + useAgent + "lenguaje"+ language;
    }
    //
    @GetMapping("/filter")
    public List<Product> getFilterByName(@RequestParam("name") String name){

        return this.productService.getProductFilterByName(name);
    }
    //

    @GetMapping("/testv1/{id}")
    public ResponseEntity<String> getTestv1(@PathVariable Long id){
        if(id == null || id ==0){
            throw new BadRequestException("El id no puede ser vacio");
        }
        String result = this.productService.getOneProductOnly((id));
        return ResponseEntity.ok().body(result);
    }

}
