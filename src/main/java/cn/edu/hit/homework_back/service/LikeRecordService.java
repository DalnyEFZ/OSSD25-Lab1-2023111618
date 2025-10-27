package cn.edu.hit.homework_back.service;

import cn.edu.hit.homework_back.entity.LikeRecord;

import java.util.List;

public interface LikeRecordService {
    int like(LikeRecord likeRecord);
    int unlike(Long anonId, Long targetId, String targetType);
    List<LikeRecord> getLikesByAnon(Long anonId);
    List<LikeRecord> getLikesByTarget(Long targetId, String targetType);
}
