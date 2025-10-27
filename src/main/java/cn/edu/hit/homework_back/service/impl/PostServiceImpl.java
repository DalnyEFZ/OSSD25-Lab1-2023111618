package cn.edu.hit.homework_back.service.impl;

import cn.edu.hit.homework_back.entity.Post;
import cn.edu.hit.homework_back.entity.User;
import cn.edu.hit.homework_back.mapper.PostMapper;
import cn.edu.hit.homework_back.mapper.UserMapper;
import cn.edu.hit.homework_back.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostMapper postMapper;

    @Autowired
    private UserMapper userMapper;

    @Override
    public List<Post> listAll() {
        return postMapper.findAll();
    }

    @Override
    public Post getById(Long id) {
        return postMapper.findByIdWithAnonCode(id);
    }

    @Override
    public List<Post> listByBoardId(Long boardId) {
        return postMapper.findByBoardIdWithAnonCode(boardId);
    }

    @Override
    public Post create(Post post) {
        // 检查匿名账号所属用户是否被封禁
        Long userId = getUserIdByAnonId(post.getAnonId());
        User user = userMapper.findById(userId);
        if (user != null && "banned".equals(user.getStatus())) {
            throw new RuntimeException("用户被封禁，无法发帖");
        }

        LocalDateTime now = LocalDateTime.now();
        post.setCreateTime(now);
        post.setUpdateTime(now);
        if (post.getStatus() == null) {
            post.setStatus("normal");
        }
        postMapper.insert(post);
        return post;
    }

    @Override
    public Post update(Post post) {
        // 可以修改自己帖子的前提是未被封禁
        Long userId = getUserIdByPostId(post.getId());
        User user = userMapper.findById(userId);
        if (user != null && "banned".equals(user.getStatus()) && !isAdmin(userId)) {
            throw new RuntimeException("用户被封禁，无法修改帖子");
        }

        post.setUpdateTime(LocalDateTime.now());
        postMapper.update(post);
        return post;
    }

    @Override
    public void delete(Long id) {
        postMapper.deleteById(id);
    }

    @Override
    public List<Post> listByUserId(Long userId) {
        return postMapper.findByUserId(userId);
    }

    // ===== 权限控制部分 =====

    @Override
    public boolean isAdmin(Long userId) {
        Integer count = userMapper.countAdminByUserId(userId);
        return count != null && count > 0;
    }

    @Override
    public boolean canModifyPost(Long userId, Long postId) {
        if (isAdmin(userId)) return true;
        Long ownerId = postMapper.findUserIdByPostId(postId);
        return ownerId != null && ownerId.equals(userId);
    }

    @Override
    public List<Post> listAllFiltered(Long boardId, String status) {
        // 如果 boardId 或 status 都为空，就返回全部帖子
        if (boardId == null && (status == null || status.isEmpty())) {
            return postMapper.findAll();
        }
        return postMapper.findAllFiltered(boardId, status);
    }

    private Long getUserIdByAnonId(Long anonId) {
        // 调用你的数据库查询匿名账号所属 userId
        return postMapper.findUserIdByAnonId(anonId);
    }

    private Long getUserIdByPostId(Long postId) {
        return postMapper.findUserIdByPostId(postId);
    }
}
