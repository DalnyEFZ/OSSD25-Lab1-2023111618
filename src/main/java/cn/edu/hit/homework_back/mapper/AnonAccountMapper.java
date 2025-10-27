package cn.edu.hit.homework_back.mapper;

import cn.edu.hit.homework_back.entity.AnonAccount;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AnonAccountMapper {

    // 插入新的匿名账号
    @Insert("INSERT INTO anon_account (user_id, code, role, status, create_time) " +
            "VALUES (#{userId}, #{code}, #{role}, 'normal', #{createTime})")
    int insert(AnonAccount account);

    // 根据实名用户ID查询匿名账号列表
    @Select("SELECT * FROM anon_account WHERE user_id = #{userId}")
    List<AnonAccount> findByUserId(Long userId);

    // 查询所有匿名账号
    @Select("SELECT * FROM anon_account")
    List<AnonAccount> findAll();

    // 删除匿名账号
    @Delete("DELETE FROM anon_account WHERE id = #{id}")
    int deleteById(Long id);

    // 封禁匿名账号
    @Update("UPDATE anon_account SET status = 'banned' WHERE id = #{id}")
    int banById(Long id);

    // 解封匿名账号
    @Update("UPDATE anon_account SET status = 'normal' WHERE id = #{id}")
    int unbanById(Long id);

    // 根据匿名账号ID查
    @Select("SELECT * FROM anon_account WHERE id = #{id}\n")
    AnonAccount findById(@Param("id") Long id);
}
