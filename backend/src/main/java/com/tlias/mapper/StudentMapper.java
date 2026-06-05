package com.tlias.mapper;

import com.tlias.pojo.Student;
import com.tlias.pojo.StudentPageQueryParam;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {

    List<Student> list(StudentPageQueryParam studentPageQueryParam);

    @Insert("insert into student(name,no,gender,phone,id_card,is_college,address,degree,graduation_date,clazz_id,create_time,update_time) " +
            "values(#{name}, #{no}, #{gender}, #{phone}, #{idCard}, #{isCollege}, #{address}, #{degree}, #{graduationDate}, #{clazzId}, #{createTime}, #{updateTime})")
    void insert(Student student);

    @Select("select * from student where id=#{id}")
    Student getById(Integer id);


    void updateById(Student student);

    void deleteByIds(List<Integer> ids);

    @Select("update student set violation_count = violation_count+1,violation_score=violation_score+#{score},update_time = now() where id=#{id}")
    void updateViolation(Integer id, Integer score);

    @MapKey("clazz_name")
    List<Map<String, Object>> countStudentClazzData();

    List<Map<String, Object>> countStudentDegreeData();
}
