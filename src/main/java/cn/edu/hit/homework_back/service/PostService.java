package cn.edu.hit.homework_back.service;

import cn.edu.hit.homework_back.entity.Post;
import java.util.List;

public interface PostService {
    List<Post> listAll();
    Post getById(Long id);
    List<Post> listByBoardId(Long boardId);
    Post create(Post post);
    Post update(Post post);
    void delete(Long id);
    List<Post> listByUserId(Long userId);

    // 权限相关
    boolean canModifyPost(Long userId, Long postId);
    boolean isAdmin(Long userId);
    List<Post> listAllFiltered(Long boardId, String status);

}
