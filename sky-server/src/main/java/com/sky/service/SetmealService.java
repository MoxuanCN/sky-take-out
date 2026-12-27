package com.sky.service;

import com.sky.dto.SetmealDTO;

/**
 * 套餐服务Service
 */
public interface SetmealService {
    /**
     * 新增套餐
     * @param setmealDTO
     */
    void save(SetmealDTO setmealDTO);
}
