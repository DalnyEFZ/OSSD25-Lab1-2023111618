package cn.edu.hit.homework_back.service.impl;

import cn.edu.hit.homework_back.entity.LikeRecord;
import cn.edu.hit.homework_back.mapper.LikeRecordMapper;
import cn.edu.hit.homework_back.service.LikeRecordService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LikeRecordServiceImpl implements LikeRecordService {

    private final LikeRecordMapper likeRecordMapper;

    public LikeRecordServiceImpl(LikeRecordMapper likeRecordMapper) {
        this.likeRecordMapper = likeRecordMapper;
    }

    @Override
    public int like(LikeRecord likeRecord) {
        return likeRecordMapper.insertLike(likeRecord);
    }

    @Override
    public int unlike(Long anonId, Long targetId, String targetType) {
        return likeRecordMapper.deleteByTarget(anonId, targetId, targetType);
    }

    @Override
    public List<LikeRecord> getLikesByAnon(Long anonId) {
        return likeRecordMapper.selectByAnonId(anonId);
    }

    @Override
    public List<LikeRecord> getLikesByTarget(Long targetId, String targetType) {
        return likeRecordMapper.selectByTarget(targetId, targetType);
    }
}
