package com.autentia.courses.mapper;

import com.autentia.courses.domain.Teacher;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface TeachersMapper {

    @Select("SELECT * FROM TEACHERS")
    List<Teacher> getTeachers();

    @Insert("INSERT INTO TEACHERS (teacherName) VALUES (#{teacherName})")
    @Options(useGeneratedKeys=true, keyProperty="idTeacher", keyColumn="IDTEACHER")
    void addTeacher(Teacher newTeacher);
}
