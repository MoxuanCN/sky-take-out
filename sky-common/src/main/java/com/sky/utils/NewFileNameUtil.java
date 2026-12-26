package com.sky.utils;

import java.util.UUID;

/**
 * 唯一文件名工具类
 */
public class NewFileNameUtil {

    /**
     * 生成唯一文件名
     * @param originalFilename 原始文件名
     * @return 新的文件名
     */
    public static String getNewFileName(String originalFilename){
        //获取后缀
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        //通过UUID生成随机ID，与后缀组合成新的文件名
        String newFilename = UUID.randomUUID().toString() + extension;
        return newFilename;
    }

}
