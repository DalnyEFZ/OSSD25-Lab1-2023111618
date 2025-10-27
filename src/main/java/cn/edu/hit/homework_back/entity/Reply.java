package cn.edu.hit.homework_back.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 回复实体
 */
@Data
public class Reply {
    private Long id;         // 回复ID
    private Long postId;     // 所属帖子ID
    private Long anonId;     // 回复匿名账号ID
    private String content;  // 回复内容
    private String status;   // normal / deleted
    private LocalDateTime createTime;

    private String anonCode;
}
