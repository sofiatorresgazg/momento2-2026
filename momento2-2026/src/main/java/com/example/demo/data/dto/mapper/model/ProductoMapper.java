package com.example.demo.data.dto.mapper.model;

import com.example.demo.data.dto.ProductoDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductoMapper {

    ProductoDTO toDTO(Producto producto);

    Producto toEntity(ProductoDTO dto);
}
