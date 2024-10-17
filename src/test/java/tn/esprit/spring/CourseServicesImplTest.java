package tn.esprit.spring;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import tn.esprit.spring.entities.Course;
import tn.esprit.spring.entities.TypeCourse;
import tn.esprit.spring.entities.Support;
import tn.esprit.spring.repositories.ICourseRepository;
import tn.esprit.spring.services.CourseServicesImpl;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@SpringBootTest
public class CourseServicesImplTest {

    private static final Logger logger = LogManager.getLogger(CourseServicesImplTest.class);

    @Autowired
    private ICourseRepository courseRepository;

    @Autowired
    private CourseServicesImpl courseServices;

    private Course course;

    @BeforeEach
    public void setUp() {
        // Initialisation d'un cours avant chaque test
        course = new Course();
        course.setLevel(1);
        course.setTypeCourse(TypeCourse.COLLECTIVE_CHILDREN);
        course.setSupport(Support.SKI);
        course.setPrice(100.0f);
        course.setTimeSlot(2);
    }

    @Order(1)
    @Test
    public void testAddCourse() {
        logger.info("Executing testAddCourse");
        Course savedCourse = courseServices.addCourse(course);
        assertNotNull(savedCourse);
        assertNotNull(savedCourse.getNumCourse());
        assertEquals(course.getLevel(), savedCourse.getLevel());
        logger.info("testAddCourse passed!");
    }

    @Order(2)
    @Test
    public void testRetrieveAllCourses() {
        logger.info("Executing testRetrieveAllCourses");
        courseServices.addCourse(course);
        List<Course> courses = courseServices.retrieveAllCourses();
        assertFalse(courses.isEmpty());
        assertEquals(1, courses.size());
        logger.info("testRetrieveAllCourses passed!");
    }

    @Order(3)
    @Test
    public void testUpdateCourse() {
        logger.info("Executing testUpdateCourse");
        Course savedCourse = courseServices.addCourse(course);
        savedCourse.setPrice(150.0f);
        Course updatedCourse = courseServices.updateCourse(savedCourse);
        assertEquals(150.0f, updatedCourse.getPrice());
        logger.info("testUpdateCourse passed!");
    }

    @Order(4)
    @Test
    public void testRetrieveCourseById() {
        logger.info("Executing testRetrieveCourseById");
        Course savedCourse = courseServices.addCourse(course);
        Course retrievedCourse = courseServices.retrieveCourse(savedCourse.getNumCourse());
        assertEquals(savedCourse.getNumCourse(), retrievedCourse.getNumCourse());
        logger.info("testRetrieveCourseById passed!");
    }

    @Order(5)
    @Test
    public void testRetrieveCourseWithInvalidId() {
        logger.info("Executing testRetrieveCourseWithInvalidId");
        Long invalidId = 999L; // Assure-toi que cet ID n'existe pas
        Exception exception = assertThrows(RuntimeException.class, () -> {
            courseServices.retrieveCourse(invalidId);
        });
        assertEquals("Course not found", exception.getMessage());
        logger.info("testRetrieveCourseWithInvalidId passed!");
    }

    @Order(6)
    @Test
    public void testAddCourseWithInvalidData() {
        logger.info("Executing testAddCourseWithInvalidData");
        Course invalidCourse = new Course();
        invalidCourse.setLevel(-1); // Donnée invalide
        invalidCourse.setTypeCourse(TypeCourse.COLLECTIVE_CHILDREN);
        invalidCourse.setSupport(Support.SKI);
        invalidCourse.setPrice(-100.0f); // Donnée invalide
        invalidCourse.setTimeSlot(2);

        Exception exception = assertThrows(RuntimeException.class, () -> {
            courseServices.addCourse(invalidCourse);
        });
        assertTrue(exception.getMessage().contains("Error while adding course"));
        logger.info("testAddCourseWithInvalidData passed!");
    }

    @Order(7)
    @Test
    public void testUpdateNonExistentCourse() {
        logger.info("Executing testUpdateNonExistentCourse");
        Course nonExistentCourse = new Course();
        nonExistentCourse.setNumCourse(999L); // ID qui n'existe pas
        nonExistentCourse.setLevel(1);
        nonExistentCourse.setTypeCourse(TypeCourse.COLLECTIVE_CHILDREN);
        nonExistentCourse.setSupport(Support.SKI);
        nonExistentCourse.setPrice(100.0f);
        nonExistentCourse.setTimeSlot(2);

        Exception exception = assertThrows(RuntimeException.class, () -> {
            courseServices.updateCourse(nonExistentCourse);
        });
        assertEquals("Course not found", exception.getMessage());
        logger.info("testUpdateNonExistentCourse passed!");
    }

    @Order(8)
    @Test
    public void testRetrieveAllCoursesWhenEmpty() {
        logger.info("Executing testRetrieveAllCoursesWhenEmpty");
        // La base de données est vide, donc cela devrait renvoyer une liste vide
        List<Course> result = courseServices.retrieveAllCourses();
        assertTrue(result.isEmpty());
        logger.info("testRetrieveAllCoursesWhenEmpty passed!");
    }

    @Order(9)
    @Test
    public void testUpdateCourseWithInvalidData() {
        logger.info("Executing testUpdateCourseWithInvalidData");
        // Ajoute un cours d'abord
        Course savedCourse = courseServices.addCourse(course);
        
        // Essaye de mettre à jour le cours avec des données invalides
        savedCourse.setPrice(-50.0f); // Donnée invalide

        Exception exception = assertThrows(RuntimeException.class, () -> {
            courseServices.updateCourse(savedCourse);
        });
        assertTrue(exception.getMessage().contains("Error while updating course"));
        logger.info("testUpdateCourseWithInvalidData passed!");
    }
}

