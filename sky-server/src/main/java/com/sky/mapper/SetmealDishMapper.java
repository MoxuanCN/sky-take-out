package com.sky.mapper;

import com.sky.entity.SetmealDish;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/*
* 菜品和套餐的关联Mapper
*/
@Mapper
public interface SetmealDishMapper {

    /*
    * 根据菜品ids查找套餐ids
    * */
    List<Long> getSetmealIdsByDishIds(List<Long> dishIds);

    /**
     * 批量插入菜品和套餐的关联数据
     * @param setmealDishes
     */
    void insertBatch(List<SetmealDish> setmealDishes);
}
