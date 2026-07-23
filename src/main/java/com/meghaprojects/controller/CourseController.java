package com.meghaprojects.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.meghaprojects.entity.Course;
import com.meghaprojects.service.ICourseService;

@Controller
public class CourseController {

    private ICourseService service;

    @Autowired
    public void setService(ICourseService service) {
        this.service = service;
    }

    // ==List Courses ==
    @GetMapping("/courselist")
    public String getAllCourses(Model model) {
        List<Course> courses = service.getAllCourses();
        model.addAttribute("courses", courses); // "courses" is the key and courses is an object
        return "courselist"; // returning the logical viewname - we should create a Thymeleaf file with
                             // viewname in Templates folder of Resourses.
    }

    // == show form ==
    @GetMapping("/showCourseForm")
    public String showForm(@ModelAttribute("course") Course course) {
        return "courseform";
    }

    // == update form ==
    @GetMapping("/updateCourseForm")
    public String updateForm(@ModelAttribute("course") Course course) {
        return "courseform";
    }

    // == register course ==
    @PostMapping("/registerCourse")
    public String registerCourse(@ModelAttribute("course") Course course) {
        service.registerCourse(course);
        return "redirect:/courselist";
    }

    // == register course ==
    @GetMapping("/deleteCourse")
    public String deleteCourseById(@RequestParam("id") Integer id) {
        service.deleteCourse(id);
        return "redirect:/courselist";
    }

}
