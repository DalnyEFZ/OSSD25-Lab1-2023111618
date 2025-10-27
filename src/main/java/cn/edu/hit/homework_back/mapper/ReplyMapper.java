package cn.edu.hit.homework_back.mapper;

import cn.edu.hit.homework_back.entity.Reply;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ReplyMapper {

    // 查询某帖子下所有回复
//    @Select("SELECT * FROM reply WHERE post_id = #{postId} ORDER BY create_time ASC")
//    List<Reply> findByPostId(Long postId);

    // 根据ID查询回复
    @Select("SELECT * FROM reply WHERE id = #{id}")
    Reply findById(Long id);

    // 新增回复
    @Insert("INSERT INTO reply (post_id, anon_id, content, status, create_time) " +
            "VALUES (#{postId}, #{anonId}, #{content}, #{status}, #{createTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Reply reply);

    // 更新回复
    @Update("UPDATE reply SET content = #{content}, status = #{status} WHERE id = #{id}")
    int update(Reply reply);

    // 删除回复
    @Delete("DELETE FROM reply WHERE id = #{id}")
    int deleteById(Long id);

    @Select("""
            SELECT r.*, a.code AS anonCode
            FROM reply r
            JOIN anon_account a ON r.anon_id = a.id
            WHERE r.post_id = #{postId}
            ORDER BY r.create_time ASC
            """)
    @Results({
            @Result(property = "anonCode", column = "anonCode")
    })
    List<Reply> findByPostId(Long postId);

    // 查询某用户所有匿名账号发的回复
    @Select("""
        SELECT r.*, a.code AS anonCode
        FROM reply r
        JOIN anon_account a ON r.anon_id = a.id
        WHERE a.user_id = #{userId}
        ORDER BY r.create_time DESC
    """)
    @Results({
            @Result(property = "anonCode", column = "anonCode")
    })
    List<Reply> findByUserId(Long userId);

    // 根据匿名账号ID查询所属用户ID
    @Select("SELECT user_id FROM anon_account WHERE id = #{anonId}")
    Long findUserIdByAnonId(Long anonId);

}
