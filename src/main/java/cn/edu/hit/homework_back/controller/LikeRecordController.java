package cn.edu.hit.homework_back.controller;

import cn.edu.hit.homework_back.entity.LikeRecord;
import cn.edu.hit.homework_back.service.LikeRecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/like")
public class LikeRecordController {

    private final LikeRecordService likeRecordService;

    public LikeRecordController(LikeRecordService likeRecordService) {
        this.likeRecordService = likeRecordService;
    }

    // 点赞
    @PostMapping("/add")
    public String addLike(@RequestBody LikeRecord likeRecord) {
        likeRecordService.like(likeRecord);
        return "点赞成功";
    }

    // 取消点赞
    @PostMapping("/remove")
    public String removeLike(@RequestParam Long anonId, @RequestParam Long targetId, @RequestParam String targetType) {
        likeRecordService.unlike(anonId, targetId, targetType);
        return "取消点赞成功";
    }

    // 查询匿名账号所有点赞记录
    @GetMapping("/list/byAnon/{anonId}")
    public List<LikeRecord> getLikesByAnon(@PathVariable Long anonId) {
        return likeRecordService.getLikesByAnon(anonId);
    }

    // 查询某目标所有点赞记录
    @GetMapping("/list/byTarget")
    public List<LikeRecord> getLikesByTarget(@RequestParam Long targetId, @RequestParam String targetType) {
        return likeRecordService.getLikesByTarget(targetId, targetType);
    }
}
