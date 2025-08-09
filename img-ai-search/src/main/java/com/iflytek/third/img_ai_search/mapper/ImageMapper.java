package com.iflytek.third.img_ai_search.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.iflytek.third.img_ai_search.entity.ImageEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ImageMapper extends BaseMapper<ImageEntity> {
    /**
     * 根据描述关键词查询所有符合条件的图片路径列表
     */
    @Select("SELECT storage_path FROM image WHERE description LIKE CONCAT('%', #{keyword}, '%')")
    List<String> selectUrlsByDescriptionKeyword(String keyword);
}