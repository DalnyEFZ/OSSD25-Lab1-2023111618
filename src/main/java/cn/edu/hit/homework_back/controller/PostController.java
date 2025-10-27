package cn.edu.hit.homework_back.controller;

import cn.edu.hit.homework_back.entity.Post;
import cn.edu.hit.homework_back.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/post")
public class PostController {

    @Autowired
    private PostService postService;

    // 管理员：查询所有帖子（可按版块和状态筛选）
    @GetMapping("/list")
    public List<Post> listAll(
            @RequestParam Long userId,
            @RequestParam(required = false) Long boardId,
            @RequestParam(required = false) String status
    ) {
        if (!postService.isAdmin(userId)) {
            throw new RuntimeException("无权限：仅管理员可查看全部帖子");
        }
        return postService.listAllFiltered(boardId, status);
    }


    // 查询单个帖子（所有人都能看）
    @GetMapping("/{id}")
    public Post get(@PathVariable Long id) {
        return postService.getById(id);
    }

    // 查询某个版块的帖子
    @GetMapping("/board/{boardId}")
    public List<Post> listByBoard(@PathVariable Long boardId) {
        return postService.listByBoardId(boardId);
    }

    // 创建帖子
    @PostMapping("/create")
    public Post create(@RequestBody Post post) {
        return postService.create(post);
    }

    // 更新帖子
    @PutMapping("/update")
    public Post update(@RequestParam Long userId, @RequestBody Post post) {
        if (!postService.canModifyPost(userId, post.getId())) {
            throw new RuntimeException("无权限修改他人帖子");
        }
        return postService.update(post);
    }

    // 删除帖子
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id, @RequestParam Long userId) {
        if (!postService.canModifyPost(userId, id)) {
            throw new RuntimeException("无权限删除他人帖子");
        }
        postService.delete(id);
    }

    // 用户查看自己所有帖子
    @GetMapping("/my-posts/{userId}")
    public List<Post> listByUser(@PathVariable Long userId) {
        return postService.listByUserId(userId);
    }
}
