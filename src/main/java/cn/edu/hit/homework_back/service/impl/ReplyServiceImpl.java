package cn.edu.hit.homework_back.service.impl;

import cn.edu.hit.homework_back.entity.Reply;
import cn.edu.hit.homework_back.entity.User;
import cn.edu.hit.homework_back.mapper.ReplyMapper;
import cn.edu.hit.homework_back.mapper.UserMapper;
import cn.edu.hit.homework_back.service.ReplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReplyServiceImpl implements ReplyService {

    @Autowired
    private ReplyMapper replyMapper;

    @Autowired
    private UserMapper userMapper;

    @Override
    public List<Reply> listByPostId(Long postId) {
        return replyMapper.findByPostId(postId);
    }

    @Override
    public Reply getById(Long id) {
        return replyMapper.findById(id);
    }

    @Override
    public Reply create(Reply reply) {
        Long userId = replyMapper.findUserIdByAnonId(reply.getAnonId());
        User user = userMapper.findById(userId);
        if (user != null && "banned".equals(user.getStatus())) {
            throw new RuntimeException("该匿名账号所属用户已被封禁，无法回复");
        }

        LocalDateTime now = LocalDateTime.now();
        reply.setCreateTime(now);
        if (reply.getStatus() == null) {
            reply.setStatus("normal");
        }
        replyMapper.insert(reply);
        return reply;
    }

    @Override
    public Reply update(Reply reply) {
        Long userId = replyMapper.findUserIdByAnonId(reply.getAnonId());
        User user = userMapper.findById(userId);
        if (user != null && "banned".equals(user.getStatus())) {
            throw new RuntimeException("该匿名账号所属用户已被封禁，无法修改回复");
        }

        if (!canModifyReply(userId, reply.getId())) {
            throw new RuntimeException("无权限修改他人回复");
        }

        replyMapper.update(reply);
        return reply;
    }

    @Override
    public void delete(Long id, Long currentUserId) {
        Reply reply = replyMapper.findById(id);
        if (reply == null) return;

        Long ownerId = replyMapper.findUserIdByAnonId(reply.getAnonId());
        User owner = userMapper.findById(ownerId);

        // 管理员可以删除任何回复
        if (isAdmin(currentUserId)) {
            replyMapper.deleteById(id);
            return;
        }

        // 非管理员必须是自己的回复
        if (!ownerId.equals(currentUserId)) {
            throw new RuntimeException("无权限删除他人回复");
        }

        // 被封禁用户无法删除自己的回复（管理员除外已经在上面处理）
        if (owner != null && "banned".equals(owner.getStatus())) {
            throw new RuntimeException("该匿名账号所属用户已被封禁，无法删除回复");
        }

        replyMapper.deleteById(id);
    }


    @Override
    public List<Reply> listByUserId(Long userId) {
        return replyMapper.findByUserId(userId);
    }

    // ===== 权限控制 =====
    @Override
    public boolean isAdmin(Long userId) {
        Integer count = userMapper.countAdminByUserId(userId);
        return count != null && count > 0;
    }

    @Override
    public boolean canModifyReply(Long userId, Long replyId) {
        if (isAdmin(userId)) return true;
        Long ownerId = replyMapper.findUserIdByAnonId(replyMapper.findById(replyId).getAnonId());
        return ownerId != null && ownerId.equals(userId);
    }
}
