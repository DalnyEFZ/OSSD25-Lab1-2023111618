package cn.edu.hit.homework_back.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 帖子实体
 */
@Data
public class Post {
    private Long id;               // 帖子ID
    private Long anonId;           // 发帖匿名账号ID
    private Long boardId;          // 所属版块ID
    private String title;          // 帖子标题
    private String content;        // 帖子内容
    private String imageUrl;       // 配图URL，可选
    private String status;         // normal/deleted/pinned
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    private String anonCode;
    private LocalDateTime lastActivity;
}
