package com.hashStuProject.studentProject.Repository;

import com.hashStuProject.studentProject.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface Repo extends JpaRepository<Student,Integer>
{
    Student findByEmail(String email);
}
