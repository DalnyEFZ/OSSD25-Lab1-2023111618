package cn.edu.hit.homework_back.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 实名用户实体类
 */
@Data
public class User {
    private Long id;                    // 用户ID
    private String studentId;           // 学号（唯一）
    private String realName;            // 姓名
    private String phone;               // 手机号
    private String password;            // 密码（加密存储）
    private String status;              // 状态：normal / banned
    private LocalDateTime createTime;   // 注册时间
    private LocalDateTime updateTime;   // 更新时间
}
