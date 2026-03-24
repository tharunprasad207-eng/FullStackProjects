package com.example.studentreg.controller;

import com.example.studentreg.model.Student;
import com.example.studentreg.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class StudentController {
    
    @Autowired
    private StudentService studentService;
    
    @GetMapping("/register")
    public String showForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("departments", new String[]{
            "Computer Science", "Information Technology", 
            "Electronics", "Mechanical", "Civil", "Electrical"
        });
        return "registration-form";
    }
    
    @PostMapping("/register")
    public String registerStudent(@Valid @ModelAttribute Student student,
                                  BindingResult result,
                                  RedirectAttributes redirectAttributes,
                                  Model model) {
        if (result.hasErrors()) {
            model.addAttribute("departments", new String[]{
                "Computer Science", "Information Technology", 
                "Electronics", "Mechanical", "Civil", "Electrical"
            });
            return "registration-form";
        }
        
        studentService.saveStudent(student);
        redirectAttributes.addFlashAttribute("message", "Student registered successfully!");
        return "redirect:/students";
    }
    
    @GetMapping("/students")
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "students-list";
    }
    
    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        studentService.deleteStudent(id);
        redirectAttributes.addFlashAttribute("message", "Student deleted successfully!");
        return "redirect:/students";
    }
}