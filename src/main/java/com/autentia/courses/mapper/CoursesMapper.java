package com.autentia.courses.mapper;

import com.autentia.courses.domain.Course;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


@Mapper
public interface CoursesMapper {

    //@Select("SELECT DISTINCT level FROM COURSES")
    List<String> getLevels();

    //@Select("SELECT c.idCourse,c.title,c.level,c.numberOfHours,c.active,t.idTeacher,t.teacherName FROM COURSES c,TEACHERS t WHERE c.idTeacher=t.idTeacher")
    List<Course> getCourses();

    //@Select("SELECT c.idCourse,c.title,c.level,c.numberOfHours,c.active,t.idTeacher,t.teacherName FROM COURSES c,TEACHERS t WHERE c.idTeacher=t.idTeacher and idCourse=#{idCourse}")
    Course getCourse(int idCurse);

    //@Insert("INSERT INTO COURSES (title,level,numberOfHours,active,idTeacher) VALUES (#{title},#{level},#{numberOfHours},#{active},#{idTeacher})")
    //@Options(useGeneratedKeys=true, keyProperty="idCourse", keyColumn="IDTEACHER")
    void addCourse(Course newCourse);

    //@Delete("DELETE FROM COURSES WHERE idCourse=#{idCourse}")
    void deleteCourse(int idCourse);

}