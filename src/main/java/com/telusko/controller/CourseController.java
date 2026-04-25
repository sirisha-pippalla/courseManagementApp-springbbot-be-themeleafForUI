package com.telusko.controller;

import com.telusko.entity.Course;
import com.telusko.service.ICourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class CourseController {
    private ICourseService service;

    @Autowired
    public void setService(ICourseService service){
        this.service = service;
    }

    //All courses list
    @GetMapping( "/courselist")
    public String getAllCourses (Model model){
        List<Course> courses=service.getAllCourses();
        model.addAttribute("courses", courses);
        return "courseList";
    }


    //show form
    @GetMapping("/showCourseForm")
    //two way binding so here we are using modelAttribute
   public String showForm(@ModelAttribute("course") Course course){
        return "courseForm";
   }

   //update form, here i m using same for update also so thats why i m returning to same "courseForm"
    @GetMapping("/updateCourseForm")
    public String updateForm(@ModelAttribute("course") Course course){
        return "courseForm";
    }

    //register course
    @PostMapping("/registerCourse")
    public String registerCourse(@ModelAttribute("course") Course course){
        service.registerCourse(course);
        return "redirect:/courselist";
    }

    @GetMapping("/deleteCourse")
    public String deleteCourseById(@RequestParam("id")  Integer id){
        service.deleteCourse(id);
        return "redirect:/courselist";
    }

}
