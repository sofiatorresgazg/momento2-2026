package com.example.demo.service;

import com.example.demo.data.dto.ProductoDTO;
import com.example.demo.data.dto.mapper.model.Producto;
import com.example.demo.data.dto.mapper.model.ProductoMapper;
import com.example.demo.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository repository;
    private final ProductoMapper mapper;

    public ProductoService(ProductoRepository repository, ProductoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public ProductoDTO guardar(ProductoDTO dto) {
        Producto producto = mapper.toEntity(dto);
        Producto guardado = repository.save(producto);
        return mapper.toDTO(guardado);
    }

    public List<Producto> listar() {
        return repository.findAll();
    }
}
