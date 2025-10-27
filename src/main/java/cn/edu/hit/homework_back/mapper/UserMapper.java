package cn.edu.hit.homework_back.mapper;

import cn.edu.hit.homework_back.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {

    // 插入新用户
    @Insert("INSERT INTO user (student_id, real_name, phone, password) VALUES (#{studentId}, #{realName}, #{phone}, #{password})")
    int insert(User user);

    // 根据学号查找用户
    @Select("SELECT * FROM user WHERE student_id = #{studentId}")
    User findByStudentId(String studentId);

    // 根据手机号查找用户
    @Select("SELECT * FROM user WHERE phone = #{phone}")
    User findByPhone(String phone);

    // 查询所有用户
    @Select("SELECT * FROM user")
    List<User> findAll();

    // 更新状态（封禁/解封）
    @Update("UPDATE user SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") String status);

    // 删除用户
    @Delete("DELETE FROM user WHERE id = #{id}")
    int deleteById(Long id);

    @Select("SELECT COUNT(*) FROM anon_account WHERE user_id = #{userId} AND role = 'admin' AND status = 'normal'")
    int countAdminByUserId(@Param("userId") Long userId);

    // 根据用户ID查询用户
    @Select("SELECT * FROM user WHERE id = #{id}")
    User findById(Long id);

    @Update("UPDATE user SET student_id = #{studentId}, real_name = #{realName}, phone = #{phone}, password = #{password}, update_time = NOW() WHERE id = #{id}")
    int updateUserInfo(User user);
}
