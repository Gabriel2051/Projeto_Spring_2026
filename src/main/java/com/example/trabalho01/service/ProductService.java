package com.example.trabalho01.service;

import com.example.trabalho01.dto.ProductDto;
import com.example.trabalho01.exception.ResourceNotFoundException;
import com.example.trabalho01.mapper.CustomModelMapper;
import com.example.trabalho01.model.ProductModel;
import com.example.trabalho01.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public ProductDto findById(long id){
        var found = productRepository.findById(id).orElseThrow(() -> new
                ResourceNotFoundException("Produto não encontrado!"));
        return CustomModelMapper.parseObject(found, ProductDto.class);
    }
    public List<ProductDto> findAll(){
        var Products = productRepository.findAll();
        return CustomModelMapper.parseObjectList(Products, ProductDto.class);
    }

    public ProductDto create(ProductDto productDto){
        ProductModel productModel = CustomModelMapper.parseObject(productDto, ProductModel.class);
        return CustomModelMapper.parseObject(productRepository.save(productModel), ProductDto.class);
    }

    public ProductDto update(ProductDto productDto){
        var found = productRepository.findById(productDto.getId()).orElseThrow(
                ()-> new ResourceNotFoundException("Produto não encontrado!")
        );
        found.setName(productDto.getName());
        found.setCategory(productDto.getCategory());
        return  CustomModelMapper.parseObject(productRepository.save(found), ProductDto.class);
    }

    public void delete(long id){
        ProductModel found = productRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Produto não encontrado!")
        );
        productRepository.delete(found);
    }
}
