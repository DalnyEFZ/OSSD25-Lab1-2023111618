package cn.edu.hit.homework_back.controller;

import cn.edu.hit.homework_back.entity.Reply;
import cn.edu.hit.homework_back.service.ReplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reply")
public class ReplyController {

    @Autowired
    private ReplyService replyService;

    @GetMapping("/post/{postId}")
    public List<Reply> listByPost(@PathVariable Long postId) {
        return replyService.listByPostId(postId);
    }

    @GetMapping("/{id}")
    public Reply get(@PathVariable Long id) {
        return replyService.getById(id);
    }

    @PostMapping("/create")
    public Reply create(@RequestBody Reply reply) {
        return replyService.create(reply);
    }

    @PutMapping("/update")
    public Reply update(@RequestParam Long userId, @RequestBody Reply reply) {
        if (!replyService.canModifyReply(userId, reply.getId())) {
            throw new RuntimeException("无权限修改他人回复");
        }
        return replyService.update(reply);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id, @RequestParam Long userId) {
        if (!replyService.canModifyReply(userId, id)) {
            throw new RuntimeException("无权限删除他人回复");
        }
        replyService.delete(id, userId);
    }

    @GetMapping("/my-replies/{userId}")
    public List<Reply> listByUser(@PathVariable Long userId) {
        return replyService.listByUserId(userId);
    }
}

