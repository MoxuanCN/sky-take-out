package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.enumeration.OperationType;
import com.sky.vo.DishVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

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


    /**
     * 新增菜品
     * @param dish
     */
    @AutoFill(value = OperationType.INSERT)
    void insert(Dish dish);

    /**
     * 菜品分页查询
     * @param dishPageQueryDTO
     * @return
     */
    Page<DishVO> pageQuery(DishPageQueryDTO dishPageQueryDTO);

    /**
     * 根据id列表批量查询菜品
     * @param ids
     * @return
     */
    List<Dish> getBatchByIds(List<Long> ids);

    /**
     * 根据id列表批量删除菜品
     * @param ids
     */
    void deleteBatchByIds(List<Long> ids);

    /**
     * 根据id查询菜品及分类名
     * @param id
     * @return
     */
    @Select("select d.id, d.name, d.category_id, d.price, d.image, d.description, d.status, d.update_time, c.name category_name " +
            "from dish d left join category c on d.category_id = c.id " +
            "where d.id = #{id}")
    DishVO getByIdWithCategoryName(Long id);

    /**
     * 修改菜品（动态更新）
     * @param dish
     */
    @AutoFill(OperationType.UPDATE)
    void update(Dish dish);

    /**
     * 根据分类id查询菜品
     * @param categoryId
     * @return
     */
    @Select("select * from dish where category_id = #{categoryId} order by create_time desc")
    List<Dish> getByCategoryId(Long categoryId);
}
