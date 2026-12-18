package com.dao.impl;

import com.dao.ProductDao;
import com.dto.CategoryProductDto;
import com.repository.ProductRepository;

import java.util.List;

public class ProductDaoImpl implements ProductDao {
    ProductRepository productRepository = new ProductRepository();

    @Override
    public List<CategoryProductDto> getCategoryProductStat() {
        return productRepository.getCategoryProductStat();
    }
}
