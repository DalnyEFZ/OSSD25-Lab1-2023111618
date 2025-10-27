package cn.edu.hit.homework_back.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Report {
    private Long id;           // 举报ID
    private Long userId;       // 举报人用户ID（实名）
    private Long targetId;     // 被举报的目标ID（帖子或回复）
    private String targetType; // 目标类型：post/reply
    private String reason;     // 举报原因
    private Integer handled;   // 是否已处理（0未处理 1已处理）
    private LocalDateTime createTime; // 举报时间
}
