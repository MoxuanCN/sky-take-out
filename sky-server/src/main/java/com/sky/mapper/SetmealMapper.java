package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.enumeration.OperationType;
import com.sky.vo.SetmealVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 套餐Mapper
 */
@Mapper
public interface SetmealMapper {
    /**
     * 根据分类id统计套餐数量
     * @param categoryId
     * @return
     */
    @Select("select count(*) from setmeal where category_id = #{categoryId}")
    Long countByCategoryId(Long categoryId);

    /**
     * 新增套餐，并返回主键id
     * @param setmeal
     */
    @AutoFill(OperationType.INSERT)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into setmeal (name, category_id, price, status, description, image, create_time, update_time, create_user, update_user) " +
            "values (#{name}, #{categoryId}, #{price}, #{status}, #{description}, #{image}, #{createTime}, #{updateTime}, #{createUser}, #{updateUser})")
    void insert(Setmeal setmeal);

    /**
     * 套餐分页查询
     * @param setmealPageQueryDTO
     * @return
     */
    Page<Setmeal> pageQuery(SetmealPageQueryDTO setmealPageQueryDTO);

    /**
     * 修改套餐动态update
     * @param setmeal
     */
    @AutoFill(OperationType.UPDATE)
    void update(Setmeal setmeal);

    /**
     * 根据id查询套餐及分类名
     * @param setmealId
     * @return
     */
    @Select("select s.id, s.category_id, s.name, s.price, s.status, s.description, s.image, s.update_time, c.name as category_name " +
            "from setmeal s left join category c on s.category_id = c.id " +
            "where s.id = #{setmealId}")
    SetmealVO getByIdWithCategoryName(Long setmealId);

    /**
     * 根据ids查询状态
     * @param ids
     * @return
     */
    List<Integer> getStatusByIds(List<Long> ids);

    /**
     * 根据ids批量删除套餐
     * @param ids
     */
    void deleteBatchByIds(List<Long> ids);
}
