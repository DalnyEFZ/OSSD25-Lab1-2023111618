package cn.edu.hit.homework_back.mapper;

import cn.edu.hit.homework_back.entity.Report;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ReportMapper {

    @Insert("INSERT INTO report(user_id, target_id, target_type, reason) VALUES(#{userId}, #{targetId}, #{targetType}, #{reason})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertReport(Report report);

    @Select("SELECT * FROM report ORDER BY create_time DESC")
    List<Report> selectAllReports();

    @Select("SELECT * FROM report WHERE id = #{id}")
    Report selectById(Long id);

    @Update("UPDATE report SET handled = #{handled} WHERE id = #{id}")
    int updateHandled(@Param("id") Long id, @Param("handled") Integer handled);

    @Delete("DELETE FROM report WHERE id = #{id}")
    int deleteById(Long id);
}
