package com.tlias.mapper;

import com.tlias.pojo.Emp;
import com.tlias.pojo.EmpQueryParam;
import com.tlias.pojo.LoginInfo;
import com.tlias.pojo.PageResult;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {
    //方式1：原始方式
//    @Select("select count(*) from emp e left join dept d on e.dept_id = d.id")
//    public long count();
//
//    @Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id " +
//            "order by e.update_time desc limit #{start},#{pageSize}")
//    public List<Emp> list(Integer start, Integer pageSize);

    //方式2：使用pageHelper
//    public List<Emp> list(String name, Short gender, LocalDate start, LocalDate end);

    //方式3：输入参数优化后的查询方式
    public List<Emp> list(EmpQueryParam empQueryParam);

    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into emp(username,name,gender,phone,job,salary,image,entry_date,dept_id,create_time,update_time) " +
            "values(#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})"
    )
    void insert(Emp emp);

    void deleteByIds(List<Integer> ids);

    Emp getById(Integer id);

    void updateById(Emp emp);

    @MapKey("job")
    List<Map<String, Object>> countEmpJobData();
    @MapKey("gender")
    List<Map<String, Object>> countEmpGenderData();

    List<Emp> listAll();

    @Select("select count(*) from emp where dept_id = #{id} for update")
    Integer countDeptNumById(Integer id);

    @Select("select id,username,name from emp where username = #{username} and password = #{password}")
    LoginInfo getByUsernameAndPassword(Emp emp);
}
