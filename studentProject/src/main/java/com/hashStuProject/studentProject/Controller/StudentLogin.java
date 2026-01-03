package com.hashStuProject.studentProject.Controller;

import com.hashStuProject.studentProject.Dto.ApiResponse;
import com.hashStuProject.studentProject.Model.Student;
import com.hashStuProject.studentProject.Repository.Repo;
import com.hashStuProject.studentProject.Service.student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class StudentLogin
{
    @Autowired
    student service;
    @GetMapping("/student/{id}")
    public ResponseEntity<ApiResponse<Student>> getById(@PathVariable Integer id)
    {
        Optional<Student> stud=service.getById(id);

        if(stud.isPresent())
        {
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(200,"Data Fetched Succesfully", stud.get()));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(404,"Data not fpund",null));
    }
}
