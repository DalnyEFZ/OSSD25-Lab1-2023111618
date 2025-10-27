package cn.edu.hit.homework_back.mapper;

import cn.edu.hit.homework_back.entity.Board;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface BoardMapper {

    // 查询所有版块
    @Select("SELECT * FROM board")
    List<Board> findAll();

    // 根据ID查询版块
    @Select("SELECT * FROM board WHERE id = #{id}")
    Board findById(Long id);

    // 新增版块
    @Insert("INSERT INTO board (name, description, create_time) VALUES (#{name}, #{description}, #{createTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Board board);

    // 更新版块
    @Update("UPDATE board SET name = #{name}, description = #{description} WHERE id = #{id}")
    int update(Board board);

    // 删除版块
    @Delete("DELETE FROM board WHERE id = #{id}")
    int deleteById(Long id);

    // 判断是否是管理员（根据 userId 在 anon_account 表）
    @Select("""
        SELECT COUNT(*) FROM anon_account 
        WHERE user_id = #{userId} 
          AND role = 'admin' 
          AND status = 'normal'
    """)
    int countAdminByUserId(@Param("userId") Long userId);
}
