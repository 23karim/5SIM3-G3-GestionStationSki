package tn.esprit.spring;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import tn.esprit.spring.entities.Course;
import tn.esprit.spring.entities.TypeCourse;
import tn.esprit.spring.entities.Support;
import tn.esprit.spring.repositories.ICourseRepository;
import tn.esprit.spring.services.CourseServicesImpl;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
        
        // Assurez-vous que le repository est vide avant chaque test
        courseRepository.deleteAll();
    }

    @Test
    @Order(1)
    public void testAddCourseValid() {
        // Test d'ajout d'un cours valide
        Course savedCourse = courseServices.addCourse(course);
        
        assertNotNull(savedCourse); // Vérifie que le cours sauvegardé n'est pas null
        assertEquals(course.getLevel(), savedCourse.getLevel()); // Vérifie que le niveau est correct
        assertEquals(course.getPrice(), savedCourse.getPrice()); // Vérifie que le prix est correct
        assertEquals(course.getTypeCourse(), savedCourse.getTypeCourse()); // Vérifie que le type de cours est correct
        assertEquals(course.getSupport(), savedCourse.getSupport()); // Vérifie que le support est correct
    }

    @Test
    @Order(2)
    public void testAddCourseInvalid() {
        // Test d'ajout d'un cours avec un prix invalide
        Course invalidCourse = new Course();
        invalidCourse.setLevel(1);
        invalidCourse.setTypeCourse(TypeCourse.COLLECTIVE_CHILDREN);
        invalidCourse.setSupport(Support.SKI);
        invalidCourse.setPrice(-50.0f); // Prix invalide
        invalidCourse.setTimeSlot(2);

        // Vérifiez que l'exception est lancée lors de l'ajout d'un cours invalide
        assertThrows(DataIntegrityViolationException.class, () -> {
            courseServices.addCourse(invalidCourse);
        });

        // Test d'ajout avec un niveau invalide
        invalidCourse.setPrice(100.0f); // Prix valide
        invalidCourse.setLevel(-1); // Niveau invalide

        // Vérifiez que l'exception est lancée lors de l'ajout d'un cours avec un niveau invalide
        assertThrows(DataIntegrityViolationException.class, () -> {
            courseServices.addCourse(invalidCourse);
        });
    }

    @Test
    @Order(3)
    public void testRetrieveAllCourses() {
        // Ajout de cours à la base de données pour le test
        courseServices.addCourse(course); // Ajoute le cours validé

        Course anotherCourse = new Course();
        anotherCourse.setLevel(2);
        anotherCourse.setTypeCourse(TypeCourse.COLLECTIVE_ADULT); // Utilise COLLECTIVE_ADULT
        anotherCourse.setSupport(Support.SNOWBOARD);
        anotherCourse.setPrice(150.0f);
        anotherCourse.setTimeSlot(3);
        
        courseServices.addCourse(anotherCourse); // Ajoute un autre cours

        // Appelle la méthode pour récupérer tous les cours
        List<Course> courses = courseServices.retrieveAllCourses();

        // Vérifie que le nombre de cours récupérés est correct
        assertEquals(2, courses.size()); // Vérifie que 2 cours ont été récupérés

        // Vérifie que les cours récupérés sont corrects
        assertEquals(course.getLevel(), courses.get(0).getLevel());
        assertEquals(course.getTypeCourse(), courses.get(0).getTypeCourse());
        assertEquals(anotherCourse.getLevel(), courses.get(1).getLevel());
        assertEquals(anotherCourse.getTypeCourse(), courses.get(1).getTypeCourse());
    }

    @Test
    @Order(4)
    public void testRetrieveAllCoursesInvalid() {
        // Assurez-vous que le repository est vide avant le test
        courseRepository.deleteAll(); // S'assure que la base de données est vide

        // Appelle la méthode pour récupérer tous les cours
        List<Course> courses = courseServices.retrieveAllCourses();

        // Vérifie que la liste des cours récupérés est vide
        assertEquals(0, courses.size(), "La liste des cours ne devrait pas contenir d'éléments.");
    }
@Test
@Order(5)
public void testUpdateCourseValid() {
    // Ajout d'un cours initial
    Course savedCourse = courseServices.addCourse(course);
    
    // Mise à jour du cours
    savedCourse.setPrice(120.0f); // Nouveau prix valide
    Course updatedCourse = courseServices.updateCourse(savedCourse);

    // Vérifie que le cours a été mis à jour correctement
    assertEquals(120.0f, updatedCourse.getPrice(), "Le prix du cours mis à jour devrait être 120.0f");
    assertEquals(savedCourse.getNumCourse(), updatedCourse.getNumCourse(), "Le numéro du cours doit rester le même.");
}
@Test
@Order(6)
public void testUpdateCourseInvalide() {
    // Test de mise à jour d'un cours qui n'existe pas
    Course nonExistentCourse = new Course();
    nonExistentCourse.setNumCourse(999L); // Numéro de cours qui n'existe pas
    nonExistentCourse.setLevel(1);
    nonExistentCourse.setTypeCourse(TypeCourse.COLLECTIVE_CHILDREN);
    nonExistentCourse.setSupport(Support.SKI);
    nonExistentCourse.setPrice(100.0f);
    nonExistentCourse.setTimeSlot(2);

    // Vérifie que l'exception est lancée lors de la mise à jour d'un cours qui n'existe pas
    RuntimeException thrownNotFound = assertThrows(RuntimeException.class, () -> {
        courseServices.updateCourse(nonExistentCourse);
    }, "Une exception doit être lancée pour un cours introuvable.");

    // Vérification du message de l'exception pour le cours non trouvé
    assertEquals("Course not found", thrownNotFound.getMessage());

    // Ajout d'un cours initial pour le test de prix invalide
    Course savedCourse = courseServices.addCourse(course);
    
    // Mise à jour avec un prix invalide
    savedCourse.setPrice(-10.0f); // Prix invalide

    // Vérifie que l'exception est lancée lors de la mise à jour avec un prix invalide
    RuntimeException thrownInvalidPrice = assertThrows(RuntimeException.class, () -> {
        courseServices.updateCourse(savedCourse);
    }, "Une exception doit être lancée pour un prix invalide.");

    // Vérification du message de l'exception pour le prix invalide
    assertEquals("Invalid price", thrownInvalidPrice.getMessage());
}
@Test
@Order(7)
public void testRetrieveCourseValid() {
    // Ajout d'un cours initial
    Course savedCourse = courseServices.addCourse(course);
    
    // Récupération du cours par son numéro
    Course retrievedCourse = courseServices.retrieveCourse(savedCourse.getNumCourse());
    
    // Vérifie que le cours récupéré n'est pas null
    assertNotNull(retrievedCourse, "Le cours récupéré ne doit pas être nul.");
    
    // Vérifie que les détails du cours récupéré sont corrects
    assertEquals(savedCourse.getNumCourse(), retrievedCourse.getNumCourse(), "Le numéro du cours doit correspondre.");
    assertEquals(savedCourse.getLevel(), retrievedCourse.getLevel(), "Le niveau du cours doit correspondre.");
    assertEquals(savedCourse.getTypeCourse(), retrievedCourse.getTypeCourse(), "Le type de cours doit correspondre.");
    assertEquals(savedCourse.getSupport(), retrievedCourse.getSupport(), "Le support doit correspondre.");
    assertEquals(savedCourse.getPrice(), retrievedCourse.getPrice(), "Le prix doit correspondre.");
}

@Test
@Order(8)
public void testRetrieveCourseNotFound() {
    // Essai de récupération d'un cours qui n'existe pas
    Long nonexistentCourseId = 999L; // ID de cours qui n'existe pas
    
    // Vérifie que l'exception est lancée lors de la récupération d'un cours introuvable
    RuntimeException thrown = assertThrows(RuntimeException.class, () -> {
        courseServices.retrieveCourse(nonexistentCourseId);
    }, "Une exception doit être lancée pour un cours introuvable.");
    
    // Vérification du message de l'exception pour le cours non trouvé
    assertEquals("Course not found", thrown.getMessage());
}


}

