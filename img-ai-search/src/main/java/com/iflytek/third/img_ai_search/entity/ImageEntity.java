package com.iflytek.third.img_ai_search.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@TableName("image")
@Data
public class ImageEntity {
    private static final long serialVersionUID = 1L; // 序列化版本号（推荐显式声明）

    /** 主键自增ID */
    @TableId(type = IdType.AUTO)         // 表示MySQL的自增主键策略
    private Long id;

    /** 用户归属标识 */
    @TableField("user_id")              // 数据库列名是下划线格式，这里做驼峰命名映射
    private Long userId;

    /** 显示名称（人类可读的名字）*/
    @TableField("display_name")
    private String displayName;

    /** 物理存储路径（如OSS对象键或本地文件系统路径）*/
    @TableField("storage_path")
    private String storagePath;

    /** 原始上传时的filename */
    @TableField("original_name")
    private String originalName;

    /** MIME类型（例如 image/jpeg, application/pdf）*/
    @TableField("mime_type")
    private String mimeType;

    /** 文件大小（字节为单位）*/
    @TableField("file_size")
    private Long fileSize;

    /** 上传时间戳 */
    @TableField("uploaded_at")
    private Date uploadedAt;

    /** 逻辑删除标记（0=未删除 1=已删除）*/
    @TableField("is_deleted")
    private Integer isDeleted;           // 通常用TINYINT(1)，对应Java中的Integer

    /** 额外备注信息 */
    @TableField("description")
    private String description;

    // 如果不用Lombok，则需要手动编写以下内容：
    /*
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    // ...其他字段同理
    */

}
