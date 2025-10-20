package org.example.softwareengineeringlab5.repository;

import org.example.softwareengineeringlab5.entity.Courses; 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CoursesRepository extends JpaRepository<Courses, Long> {
    List<Courses> findAll();
}