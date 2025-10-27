package cn.edu.hit.homework_back.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 匿名账号（饼干）
 */
@Data
public class AnonAccount {
    private Long id;
    private Long userId;
    private String code;          // 6位匿名代号
    private String role;          // user/admin
    private LocalDateTime createTime;
    private LocalDateTime lastUsedTime;
    private String status;        // normal/banned
}

