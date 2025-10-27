package cn.edu.hit.homework_back.controller;

import cn.edu.hit.homework_back.entity.Post;
import cn.edu.hit.homework_back.entity.Reply;
import cn.edu.hit.homework_back.service.PostService;
import cn.edu.hit.homework_back.service.ReplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Dalny_EFZ
 * @version 1.0
 */
@RestController
@RequestMapping("/api/user")
public class MyPostsController {
    @Autowired
    private PostService postService;

    @Autowired
    private ReplyService replyService;

    @GetMapping("/{userId}/my-posts")
    public List<Post> getMyPosts(@PathVariable Long userId) {
        return postService.listByUserId(userId);
    }

    @GetMapping("/{userId}/my-replies")
    public List<Reply> getMyReplies(@PathVariable Long userId) {
        return replyService.listByUserId(userId);
    }
}
