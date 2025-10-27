package cn.edu.hit.homework_back.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LikeRecord {
    private Long id;           // 点赞ID
    private Long anonId;       // 点赞匿名账号ID
    private Long targetId;     // 目标ID（帖子或回复）
    private String targetType; // 点赞目标类型：post/reply
    private LocalDateTime createTime; // 点赞时间
}
