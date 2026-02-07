package com.example.studentapp.service;


import com.example.studentapp.model.StudentDetails;
import com.example.studentapp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {


    @Autowired
    StudentRepository studentRepository;


    public void savestudent(StudentDetails s) {

        studentRepository.save(s);
    }

    public void saveAll(List<StudentDetails> s) {

        studentRepository.saveAll(s);
    }

    public List<StudentDetails> getAllStudents() {
        return studentRepository.findAll();
    }

    public StudentDetails findbyrollno(int rollno) {
        return studentRepository.findById(rollno).get();
    }

    public void deleteStudent(int rollno) {
        studentRepository.deleteById(rollno);
    }




}
