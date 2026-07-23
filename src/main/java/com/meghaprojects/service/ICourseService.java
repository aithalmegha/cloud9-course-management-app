package com.meghaprojects.service;

import java.util.List;

import com.meghaprojects.entity.Course;

public interface ICourseService {

    public List<Course> getAllCourses();

    public void registerCourse(Course course);

    public void deleteCourse(Integer id);
}
