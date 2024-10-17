package tn.esprit.spring.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.entities.Course;
import tn.esprit.spring.entities.TypeCourse;
import tn.esprit.spring.services.ICourseServices;

import java.util.List;

@Tag(name = "\uD83D\uDCDA Course Management")
@RestController
@RequestMapping("/course")
@RequiredArgsConstructor
public class CourseRestController {

    private static final Logger logger = LogManager.getLogger(CourseRestController.class);
    private final ICourseServices courseServices;

    @Operation(description = "Add Course")
    @PostMapping("/add")
    public Course addCourse(@RequestBody Course course) {
        logger.info("Request received to add course: {}", course);
        return courseServices.addCourse(course);
    }

    @Operation(description = "Retrieve all Courses")
    @GetMapping("/all")
    public List<Course> getAllCourses() {
        logger.info("Request received to retrieve all courses");
        return courseServices.retrieveAllCourses();
    }

    @Operation(description = "Update Course")
    @PutMapping("/update")
    public Course updateCourse(@RequestBody Course course) {
        logger.info("Request received to update course with id: {}", course.getNumCourse());
        return courseServices.updateCourse(course);
    }

    @Operation(description = "Retrieve Course by Id")
    @GetMapping("/get/{id-course}")
    public Course getById(@PathVariable("id-course") Long numCourse) {
        logger.info("Request received to retrieve course with id: {}", numCourse);
        return courseServices.retrieveCourse(numCourse);
    }

    @Operation(description = "Retrieve Courses by Type")
    @GetMapping("/type/{typeCourse}")
    public List<Course> findByTypeCourse(@PathVariable TypeCourse typeCourse) {
        logger.info("Request received to find courses by type: {}", typeCourse);
        return courseServices.findByTypeCourse(typeCourse);
    }

    @Operation(description = "Count Total Courses")
    @GetMapping("/countTotal")
    public long countTotalCourses() {
        logger.info("Request received to count total courses");
        return courseServices.countTotalCourses();
    }
}

