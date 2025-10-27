package cn.edu.hit.homework_back.service;

import cn.edu.hit.homework_back.entity.Reply;
import java.util.List;

public interface ReplyService {
    List<Reply> listByPostId(Long postId);
    Reply getById(Long id);
    Reply create(Reply reply);
    Reply update(Reply reply);
    void delete(Long id, Long currentUserId);
    List<Reply> listByUserId(Long userId);

    // 权限相关
    boolean isAdmin(Long userId);
    boolean canModifyReply(Long userId, Long replyId);
}