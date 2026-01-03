package com.hashStuProject.studentProject.Service;

import com.hashStuProject.studentProject.Model.Student;
import com.hashStuProject.studentProject.Repository.Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@Service
public class student {
    @Autowired
    Repo jpa;
    public Optional<Student> getById(Integer id)
    {
        return jpa.findById(id);
    }
}

