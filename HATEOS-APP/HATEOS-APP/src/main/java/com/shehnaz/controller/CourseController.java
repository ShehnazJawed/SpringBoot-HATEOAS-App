package com.shehnaz.controller;

import com.shehnaz.model.Course;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CourseController {

    @GetMapping("/course")
    public ResponseEntity<Course> getCourseInfo(){
        Course course=new Course(1,"Java","Telusko",1000);
        Link link=WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(CourseController.class).getAiInfo()).withRel("courses");
        course.add(link);
        return ResponseEntity.ok(course);
    }

    @GetMapping("/courses")
    public ResponseEntity<List> getAiInfo(){
        Course course=new Course(2,"AI Engineering","Telusko",10000);
        List<Course> courses=List.of(new Course(3,"System Design","Telusko",50000),new Course(4,"Python","Telusko",90000),new Course(2,"AI Engineering","Telusko",10000));
        return new ResponseEntity<List>(courses, HttpStatus.OK);
    }
}
