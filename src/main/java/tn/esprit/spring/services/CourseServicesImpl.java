package tn.esprit.spring.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.entities.Course;
import tn.esprit.spring.entities.TypeCourse;
import tn.esprit.spring.repositories.ICourseRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

@AllArgsConstructor
@Service
public class CourseServicesImpl implements ICourseServices {

    private static final Logger logger = LogManager.getLogger(CourseServicesImpl.class);
    private final ICourseRepository courseRepository;

    @Override
    public List<Course> retrieveAllCourses() {
        logger.info("Fetching all courses");
        List<Course> courses = courseRepository.findAll();
        logger.debug("Number of courses retrieved: " + courses.size());
        return courses;
    }

    @Override
    public Course addCourse(Course course) {
        logger.info("Adding a new course: " + course);
        
        // Validation des données d'entrée
        if (course.getLevel() < 0 || course.getPrice() < 0) {
            logger.error("Error while adding course: invalid level or price");
            throw new RuntimeException("Invalid level or price");
        }

        try {
            Course savedCourse = courseRepository.save(course);
            logger.debug("Course added successfully: " + savedCourse);
            return savedCourse;
        } catch (Exception e) {
            logger.error("Error while adding course", e);
            throw new RuntimeException("Error while adding course", e);
        }
    }

    @Override
    public Course updateCourse(Course course) {
        logger.info("Updating course: " + course.getNumCourse());
        
        // Vérification de l'existence du cours
        if (course.getNumCourse() == null || !courseRepository.existsById(course.getNumCourse())) {
            logger.error("Error while updating course: course not found");
            throw new RuntimeException("Course not found");
        }

        // Validation des données d'entrée
        if (course.getPrice() < 0) {
            logger.error("Error while updating course: invalid price");
            throw new RuntimeException("Invalid price");
        }

        try {
            Course updatedCourse = courseRepository.save(course);
            logger.debug("Course updated successfully: " + updatedCourse);
            return updatedCourse;
        } catch (Exception e) {
            logger.error("Error while updating course", e);
            throw new RuntimeException("Error while updating course", e);
        }
    }

    @Override
    public Course retrieveCourse(Long numCourse) {
        logger.info("Retrieving course with id: " + numCourse);
        return courseRepository.findById(numCourse)
            .orElseThrow(() -> {
                logger.error("Course not found with id: " + numCourse);
                return new RuntimeException("Course not found");
            });
    }

 @Override
    public List<Course> findByTypeCourse(TypeCourse typeCourse) {
        logger.info("Finding courses of type: " + typeCourse);
        try {
            List<Course> courses = courseRepository.findByTypeCourse(typeCourse);
            if (courses == null) {
                logger.error("No courses found for type: " + typeCourse);
                throw new IllegalArgumentException("No courses found for the specified type course.");
            }
            return courses;
        } catch (Exception e) {
            logger.error("Error occurred while finding courses: " + e.getMessage());
            throw new RuntimeException("An error occurred while retrieving courses: " + e.getMessage(), e);
        }
    }

    // Nouvelle méthode pour compter le nombre total de cours
    @Override
    public long countTotalCourses() {
        logger.info("Counting total number of courses");
        try {
            long count = courseRepository.count();
            if (count < 0) {
                logger.error("Count returned negative: " + count);
                throw new IllegalStateException("Count cannot be negative.");
            }
            return count;
        } catch (Exception e) {
            logger.error("Error occurred while counting courses: " + e.getMessage());
            throw new RuntimeException("An error occurred while counting courses: " + e.getMessage(), e);
        }
    }
}

