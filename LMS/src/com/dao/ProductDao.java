package com.dao;

import com.dto.CategoryProductDto;

import java.util.List;

public interface ProductDao {
    List<CategoryProductDto> getCategoryProductStat();
}
