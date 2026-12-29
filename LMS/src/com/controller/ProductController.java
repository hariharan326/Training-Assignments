package com.controller;

import com.dao.ProductDao;
import com.dao.impl.ProductDaoImpl;
import com.dto.CategoryProductDto;

import java.util.ArrayList;
import java.util.List;

public class ProductController {
    ProductDao productDao = new ProductDaoImpl();
    public List<CategoryProductDto> getCategoryProductStat(){
        return productDao.getCategoryProductStat();
    }
}
