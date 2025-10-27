package cn.edu.hit.homework_back.mapper;

import cn.edu.hit.homework_back.entity.LikeRecord;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface LikeRecordMapper {

    @Insert("INSERT INTO like_record(anon_id, target_id, target_type) VALUES(#{anonId}, #{targetId}, #{targetType})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertLike(LikeRecord likeRecord);

    @Select("SELECT * FROM like_record WHERE anon_id = #{anonId}")
    List<LikeRecord> selectByAnonId(Long anonId);

    @Select("SELECT * FROM like_record WHERE target_id = #{targetId} AND target_type = #{targetType}")
    List<LikeRecord> selectByTarget(@Param("targetId") Long targetId, @Param("targetType") String targetType);

    @Delete("DELETE FROM like_record WHERE id = #{id}")
    int deleteById(Long id);

    @Delete("DELETE FROM like_record WHERE anon_id = #{anonId} AND target_id = #{targetId} AND target_type = #{targetType}")
    int deleteByTarget(@Param("anonId") Long anonId, @Param("targetId") Long targetId, @Param("targetType") String targetType);
}
