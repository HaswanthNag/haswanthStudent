package com.hashStuProject.studentProject.Service;

import com.hashStuProject.studentProject.Model.Student;
import com.hashStuProject.studentProject.Repository.Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class admin
{
    @Autowired
    Repo jpa;
    public List<Student> getAll()
    {
        return jpa.findAll();
    }
    public void save(Student stu)
    {
        jpa.save(stu);
    }
    public Optional<Student> getById(Integer id)
    {
        return jpa.findById(id);
    }
    public Student putById(Integer id,Student stu)
    {
        if(jpa.existsById(id))
        {
            Optional<Student> opStudent=jpa.findById(id);
            Student existingStudent=opStudent.get();
            if(stu.getPassword()!=null)
            {
                existingStudent.setPassword(stu.getPassword());
            }
            if(stu.getEmail()!=null)
            {
                existingStudent.setEmail(stu.getEmail());
            }
            if(stu.getCheMarks()>-1)
            {
                existingStudent.setCheMarks(stu.getCheMarks());
            }
            if(stu.getPyMarks()>-1)
            {
                existingStudent.setPyMarks(stu.getPyMarks());
            }
            if(stu.getMathMarks()>-1)
            {
                existingStudent.setMathMarks(stu.getMathMarks());
            }
            if(stu.getName()!=null)
            {
                existingStudent.setName(stu.getName());
            }
            return existingStudent;

        }
        return null;
    }
    public boolean deleteById(Integer id)
    {
        if(jpa.existsById(id))
        {
            jpa.deleteById(id);
            return true;
        }
        return false;
    }
    public Student getTop()
    {
        List<Student> toppp=jpa.findAll();
        if(toppp.isEmpty())
        {
            throw new RuntimeException("No students found");
        }
        int topMarks=Integer.MIN_VALUE;
        Student topStu=null;
        for(Student s:toppp)
        {
            int present;
            present=s.getCheMarks()+s.getPyMarks()+s.getMathMarks();
            if(topMarks<present)
            {
                topMarks=present;
                topStu=s;
            }
        }
        return topStu;
    }
    public Student getLeast()
    {
        List<Student> toppp=jpa.findAll();
        if(toppp.isEmpty())
        {
            throw new RuntimeException("No students found");
        }
        int topMarks=Integer.MAX_VALUE;
        Student topStu=null;
        for(Student s:toppp)
        {
            int present;
            present=s.getCheMarks()+s.getPyMarks()+s.getMathMarks();
            if(topMarks>present)
            {
                topMarks=present;
                topStu=s;
            }
        }
        return topStu;
    }
}
