package com.project.Studentmanagingproject.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Studentmanagingproject.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{

}
