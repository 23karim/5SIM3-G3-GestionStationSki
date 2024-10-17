package tn.esprit.spring;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.spring.entities.Course;
import tn.esprit.spring.entities.TypeCourse;
import tn.esprit.spring.repositories.ICourseRepository;
import tn.esprit.spring.services.CourseServicesImpl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class CourseServicesImplTestMockito {

    private static final Logger logger = LogManager.getLogger(CourseServicesImplTestMockito.class);

    @Mock
    private ICourseRepository courseRepository;

    @InjectMocks
    private CourseServicesImpl courseServices;

    @org.junit.jupiter.api.Test
    void testFindByTypeCourse() {
        // Arrange
        Course course = new Course();
        course.setTypeCourse(TypeCourse.COLLECTIVE_CHILDREN);

        List<Course> expectedCourses = new ArrayList<>();
        expectedCourses.add(course);
        when(courseRepository.findByTypeCourse(TypeCourse.COLLECTIVE_CHILDREN)).thenReturn(expectedCourses);

        // Act
        logger.info("Executing testFindByTypeCourse");
        List<Course> actualCourses = courseServices.findByTypeCourse(TypeCourse.COLLECTIVE_CHILDREN);

        // Assert
        assertNotNull(actualCourses);
        assertEquals(1, actualCourses.size());
        assertEquals(TypeCourse.COLLECTIVE_CHILDREN, actualCourses.get(0).getTypeCourse());
        logger.info("testFindByTypeCourse passed!");
    }

    @org.junit.jupiter.api.Test
    void testCountTotalCourses() {
        // Arrange
        when(courseRepository.count()).thenReturn(5L);

        // Act
        logger.info("Executing testCountTotalCourses");
        long totalCount = courseServices.countTotalCourses();

        // Assert
        assertEquals(5L, totalCount);
        logger.info("testCountTotalCourses passed!");
    }

    // Tests de comportement anormal pour findByTypeCourse
    @org.junit.jupiter.api.Test
    void testFindByTypeCourse_NullType() {
        // Arrange
        when(courseRepository.findByTypeCourse(null)).thenReturn(new ArrayList<>());

        // Act
        logger.info("Executing testFindByTypeCourse_NullType");
        List<Course> actualCourses = courseServices.findByTypeCourse(null);

        // Assert
        assertNotNull(actualCourses);
        assertTrue(actualCourses.isEmpty(), "Expected empty list when type course is null.");
        logger.info("testFindByTypeCourse_NullType passed!");
    }

    @org.junit.jupiter.api.Test
    void testFindByTypeCourse_NoCoursesFound() {
        // Arrange
        when(courseRepository.findByTypeCourse(TypeCourse.COLLECTIVE_CHILDREN)).thenReturn(new ArrayList<>());

        // Act
        logger.info("Executing testFindByTypeCourse_NoCoursesFound");
        List<Course> actualCourses = courseServices.findByTypeCourse(TypeCourse.COLLECTIVE_CHILDREN);

        // Assert
        assertNotNull(actualCourses);
        assertTrue(actualCourses.isEmpty(), "Expected empty list when no courses found for given type.");
        logger.info("testFindByTypeCourse_NoCoursesFound passed!");
    }

    // Tests de comportement anormal pour countTotalCourses
    @org.junit.jupiter.api.Test
    void testCountTotalCourses_ErrorInCount() {
        // Arrange
        when(courseRepository.count()).thenThrow(new RuntimeException("Database error"));

        // Act
        logger.info("Executing testCountTotalCourses_ErrorInCount");
        Exception exception = assertThrows(RuntimeException.class, () -> {
            courseServices.countTotalCourses();
        });

        // Assert
        assertEquals("Database error", exception.getMessage());
        logger.info("testCountTotalCourses_ErrorInCount passed!");
    }

    @org.junit.jupiter.api.Test
    void testCountTotalCourses_NegativeCount() {
        // Arrange
        when(courseRepository.count()).thenReturn(-1L); // Simuler un comptage négatif

        // Act
        logger.info("Executing testCountTotalCourses_NegativeCount");
        long totalCount = courseServices.countTotalCourses();

        // Assert
        assertTrue(totalCount < 0, "Expected negative count.");
        logger.info("testCountTotalCourses_NegativeCount passed!");
    }
}

