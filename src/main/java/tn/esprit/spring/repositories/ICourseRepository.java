package tn.esprit.spring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.entities.Course;
import tn.esprit.spring.entities.TypeCourse;

import java.util.List;

public interface ICourseRepository extends JpaRepository<Course, Long> {
    
    // Méthode pour trouver les cours par TypeCourse
    List<Course> findByTypeCourse(TypeCourse typeCourse);

    // Méthode pour compter le nombre total de cours
    long count(); // Utilisation de la méthode intégrée
}

