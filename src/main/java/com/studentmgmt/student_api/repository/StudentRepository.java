package com.studentmgmt.student_api.repository;

import com.studentmgmt.student_api.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepository extends JpaRepository<Student, Long> {

}


