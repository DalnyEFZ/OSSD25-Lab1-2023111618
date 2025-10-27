package cn.edu.hit.homework_back.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 版块实体
 */
@Data
public class Board {
    private Long id;                // 版块ID
    private String name;            // 版块名称
    private String description;     // 版块描述
    private LocalDateTime createTime; // 创建时间
}
