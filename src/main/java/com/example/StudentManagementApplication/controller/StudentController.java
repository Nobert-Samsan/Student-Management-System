package com.example.StudentManagementApplication.controller;


import com.example.StudentManagementApplication.model.Student;
import org.springframework.ui.Model;

import com.example.StudentManagementApplication.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class StudentController {

    @Autowired
    StudentService studentService;
    @GetMapping("/students")
    public String listStudents(Model model){

        model.addAttribute("student",studentService.getAllStudents());
        return "students";

    }

    @GetMapping("/students/new")
    public String createStudentForm(Model model){
        Student student= new Student();
        model.addAttribute("student",student);
        return "create_student";
    }

    @GetMapping("student/edit/{id}")
    public String editStudentForm(@PathVariable int id,Model model){
        model.addAttribute("student",studentService.getStudentById(id));
        return "edit_student";
    }

    @PostMapping("/students")
    public String saveStudent(@ModelAttribute Student student)
    {
        studentService.saveStudent(student);
        return "redirect:/students";
    }

    @PostMapping("student/{id}")
    public String updateStudent(@PathVariable int id,Student student)
    {
        Student existingStudent = studentService.getStudentById(id);
        existingStudent.setId(id);
        existingStudent.setFirstName(student.getFirstName());
        existingStudent.setLastName(student.getLastName());
        existingStudent.setEmail(student.getEmail());

        studentService.updateStudent(existingStudent);
        return "redirect:/students";

    }

    @GetMapping("/student/{id}")
    public String deleteStudent(@PathVariable int id){
        studentService.deleteStudentById(id);
        return "redirect:/students";
    }



}
