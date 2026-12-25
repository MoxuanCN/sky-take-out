package com.sky.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * 菜品Mapper
 */
@Mapper
public interface DishMapper {

    /**
     * 根据分类id统计菜品数量
     * @param categoryId
     * @return
     */
    @Select("select count(*) from dish where category_id = #{categoryId}")
    Long countByCategoryId(Long categoryId);
}
