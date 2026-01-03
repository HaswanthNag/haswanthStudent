package com.hashStuProject.studentProject.Controller;

import com.hashStuProject.studentProject.Dto.ApiResponse;
import com.hashStuProject.studentProject.Model.Student;
import com.hashStuProject.studentProject.Service.admin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class AdminLogin
{
       @Autowired
       admin service;
       @GetMapping("/admin")
       public List<Student> getAll()
       {

           return service.getAll();
       }
       @GetMapping("/admin/{id}")
       public ResponseEntity<ApiResponse<Optional<Student>>> getById(@PathVariable Integer id)
       {
           Optional<Student> stu=service.getById(id);
           if(stu.isPresent())
           {
               return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(200,"Data Fetched Succesfully",stu));
           }
           return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(404,"Data not fpund",stu));
       }
       @PostMapping("/admin")
        public ResponseEntity<ApiResponse<Student>> saveStu(@RequestBody Student stu)
       {
            try
            {   service.save(stu);
                return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(
                        201,
                        "Data Entered Succesfully",
                        stu
                ));
            }
            catch(DataIntegrityViolationException e)
            {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(400,"Duplicate data not allowed",null));
            }
            catch (Exception e)
            {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse<>(500,"SomeThingWentWrong",null));
            }

       }
       @PutMapping("/admin/{id}")
       public ResponseEntity<ApiResponse<Student>> putById(@RequestBody Student stu,@PathVariable Integer id)
       {
           Student stud=service.putById(id,stu);
           if(stud!=null)
           {
               return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(200,"Data modified succesfully",stud));
           }
           return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(404,"Check the data once",null));
       }
       @DeleteMapping("/admin/{id}")
       public String deleteById(@PathVariable Integer id)
       {
           boolean ifFound =service.deleteById(id);
           if(ifFound)
           {
               return "Successfully Deleted student with Id:"+id;
           }
           return "There is no student with Id:"+id;
       }
       @GetMapping("/admin/top")
       public Student getTop()
       {
            return service.getTop();
       }
       @GetMapping("/admin/least")
       public Student getLeast()
       {
           return service.getLeast();
       }

}
