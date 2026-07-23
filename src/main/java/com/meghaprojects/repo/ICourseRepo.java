package com.meghaprojects.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.meghaprojects.entity.Course;

@Repository
public interface ICourseRepo extends CrudRepository<Course, Integer> {

}
