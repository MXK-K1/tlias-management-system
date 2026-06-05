package com.tlias.mapper;

import com.tlias.pojo.Dept;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * ClassName:DeptMapper
 * Package: com.tlias.mapper
 * DescriptIOn:
 *
 * @Author MAX-K
 * @Create 2025/6/7 18:50
 * @Version 1.0
 */
@Mapper
public interface DeptMapper {
//    @Results({
//            @Result(property = "createTime", column = "create_time"),
//            @Result(property = "updateTime", column = "update_time")
//    })
    @Select("select id,name,create_time,update_time from dept order by update_time desc")
    List<Dept> findAll();

    @Select("delete from dept where id=#{id}")
    void deleteById(Integer id);

    @Select("insert into dept(name,create_time,update_time) values(#{name},#{createTime},#{updateTime})")
    void add(Dept dept);

    @Select("select id,name,create_time,update_time from dept where id=#{id}")
    Dept findDeptById(Integer id);

    @Select("update dept set name=#{name},create_time=#{createTime},update_time=#{updateTime} where id=#{id}")
    void update(Dept dept);
}

