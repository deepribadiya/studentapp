package com.example.studentapp.controller;


import com.example.studentapp.model.StudentDetails;
import com.example.studentapp.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("students")
public class StudentController {

    @Autowired
    StudentService studentService;


    @PostMapping("save")
    public void saveStudent(@RequestBody StudentDetails studentDetails) {
        studentService.savestudent(studentDetails);
    }

    @PostMapping("saveall")
    public void saveAllStudents(@RequestBody List<StudentDetails> studentDetailsList) {
        studentService.saveAll(studentDetailsList);
    }

    @GetMapping("getall")
    public List<StudentDetails> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("getbyrollno/{rollno}")
    public StudentDetails getStudentByRollNo(@PathVariable int rollno) {
        return studentService.findbyrollno(rollno);
    }


    @DeleteMapping("delete/{rollno}")
    public void deleteStudent(@PathVariable int rollno) {
        studentService.deleteStudent(rollno);
    }


    public Logger logger = Logger.getLogger(StudentController.class.getName());

    @PostMapping("upload-files")
    public ResponseEntity<?>  uploadMultiPartFile(@RequestParam("image") MultipartFile file) {

        logger.info("image name is " + file.getOriginalFilename());

        return ResponseEntity.ok("image uploaded successfully");
    }



}
