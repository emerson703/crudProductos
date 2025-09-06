package com.example.ejercicio.util;

import com.example.ejercicio.dto.ProductDTO;
import com.example.ejercicio.repository.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductMapper INSTANCE = Mappers.getMapper( ProductMapper.class );

    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "precio",target = "precio")
    ProductDTO ProdcutToProduct(Product product);

    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "precio",target = "precio")
    ProductDTO ProdcutToProductDTO(ProductDTO productDTO);
    List<ProductDTO> toDoListProduct(List<Product> products);
}
