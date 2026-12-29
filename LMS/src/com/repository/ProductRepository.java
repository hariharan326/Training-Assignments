package com.repository;

import com.dto.CategoryProductDto;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {

    public List<CategoryProductDto> getCategoryProductStat(){
        List<CategoryProductDto> list = new ArrayList<>();

        try(Connection con = DBConnection.dbConnect()){
            String sql = """
                    select c.name as category_name,
                    count(p.id) as number_of_products
                    from category c
                    left join product p on p.category_id=c.id
                    group by c.id,c.name
                    """;
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst = stmt.executeQuery();
            while(rst.next()) {
                list.add(new CategoryProductDto(
                        rst.getString("category_name"),
                        rst.getInt("number_of_products")));

            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;
    }
}
