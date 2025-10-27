package cn.edu.hit.homework_back.mapper;

import cn.edu.hit.homework_back.entity.Post;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PostMapper {

    // 查询所有帖子
    @Select("SELECT * FROM post ORDER BY create_time DESC")
    List<Post> findAll();

    // 根据ID查询帖子
    @Select("SELECT * FROM post WHERE id = #{id}")
    Post findById(Long id);

    // 查询某个版块的帖子
    @Select("SELECT * FROM post WHERE board_id = #{boardId} ORDER BY create_time DESC")
    List<Post> findByBoardId(Long boardId);

    // 新增帖子
    @Insert("INSERT INTO post (anon_id, board_id, title, content, image_url, status, create_time, update_time) " +
            "VALUES (#{anonId}, #{boardId}, #{title}, #{content}, #{imageUrl}, #{status}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Post post);

    // 更新帖子
    @Update("UPDATE post SET title = #{title}, content = #{content}, image_url = #{imageUrl}, status = #{status}, update_time = #{updateTime} WHERE id = #{id}")
    int update(Post post);

    // 删除帖子
    @Delete("DELETE FROM post WHERE id = #{id}")
    int deleteById(Long id);

    @Select("""
            SELECT p.*, a.code AS anonCode
            FROM post p
            JOIN anon_account a ON p.anon_id = a.id
            WHERE p.id = #{id}
            """)
    @Results({
            @Result(property = "anonCode", column = "anonCode")
    })
    Post findByIdWithAnonCode(Long id);

    @Select("""
    SELECT p.*, a.code AS anonCode,
           IFNULL(MAX(r.create_time), p.create_time) AS lastActivity
    FROM post p
    JOIN anon_account a ON p.anon_id = a.id
    LEFT JOIN reply r ON r.post_id = p.id AND r.status='normal'
    WHERE p.board_id = #{boardId}
    GROUP BY p.id
    ORDER BY 
        CASE WHEN p.status='pinned' THEN 1 ELSE 0 END DESC,
        lastActivity DESC
""")
    @Results({
            @Result(property = "anonCode", column = "anonCode"),
            @Result(property = "lastActivity", column = "lastActivity")
    })
    List<Post> findByBoardIdWithAnonCode(Long boardId);

    // 查询某用户所有匿名账号发的帖子
    @Select("""
        SELECT p.*, a.code AS anonCode
        FROM post p
        JOIN anon_account a ON p.anon_id = a.id
        WHERE a.user_id = #{userId}
        ORDER BY p.create_time DESC
    """)
    @Results({
            @Result(property = "anonCode", column = "anonCode")
    })
    List<Post> findByUserId(Long userId);

    // 根据帖子ID查发帖者的 userId
    @Select("""
    SELECT a.user_id
    FROM post p
    JOIN anon_account a ON p.anon_id = a.id
    WHERE p.id = #{postId}
""")
    Long findUserIdByPostId(Long postId);

    @Select("<script>" +
            "SELECT p.*, a.code AS anonCode " +
            "FROM post p " +
            "JOIN anon_account a ON p.anon_id = a.id " +
            "<where> " +
            "  1=1 " +
            "  <if test='boardId != null'> AND p.board_id = #{boardId} </if> " +
            "  <if test='status != null and status != \"\"'> AND p.status = #{status} </if> " +
            "</where> " +
            "ORDER BY p.create_time DESC" +
            "</script>")
    @Results({
            @Result(property = "anonCode", column = "anonCode")
    })
    List<Post> findAllFiltered(@Param("boardId") Long boardId, @Param("status") String status);

    @Select("SELECT user_id FROM anon_account WHERE id = #{anonId}")
    Long findUserIdByAnonId(Long anonId);
}
