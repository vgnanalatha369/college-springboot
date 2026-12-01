
package com.example.demo.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Student;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private ArrayList<Student> students = new ArrayList<>();

    // Constructor with sample student records
    public StudentController() {

        students.add(new Student(101, "Rahul", 21,
                "Male", "CSE", "rahul@gmail.com", 85.5));

        students.add(new Student(102, "Priya", 20,
                "Female", "ECE", "priya@gmail.com", 92.0));

        students.add(new Student(103, "Arjun", 22,
                "Male", "CSE", "arjun@gmail.com", 78.5));

        students.add(new Student(104, "Sneha", 21,
                "Female", "IT", "sneha@gmail.com", 88.0));
    }

    // 1. GET - Display all students
    @GetMapping
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    // 2. GET - Display student by ID
    @GetMapping("/{id}")
    public Object getStudentById(@PathVariable int id) {

        for (Student s : students) {
            if (s.getStudentId() == id) {
                return s;
            }
        }

        return "Student not found";
    }

    // 3. GET - Search students by department
    @GetMapping("/department")
    public List<Student> getStudentsByDepartment(
            @RequestParam String name) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getDepartment().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }

        return result;
    }

    // 4. GET - Search students by name
    @GetMapping("/search")
    public List<Student> searchStudents(
            @RequestParam String name) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getStudentName().toLowerCase()
                    .contains(name.toLowerCase())) {
                result.add(s);
            }
        }

        return result;
    }

    // 5. GET - Filter students by minimum marks
    @GetMapping("/filter")
    public List<Student> filterStudents(
            @RequestParam double minMarks) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getMarks() >= minMarks) {
                result.add(s);
            }
        }

        return result;
    }

    // 6. POST - Add a new student
    @PostMapping
    public String addStudent(@RequestBody Student student) {

        for (Student s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                return "Student ID already exists";
            }
        }

        students.add(student);

        return "Student added successfully";
    }

    // 7. PUT - Update student details
    @PutMapping("/{id}")
    public String updateStudent(
            @PathVariable int id,
            @RequestBody Student updatedStudent) {

        for (Student s : students) {

            if (s.getStudentId() == id) {

                s.setStudentName(updatedStudent.getStudentName());
                s.setAge(updatedStudent.getAge());
                s.setGender(updatedStudent.getGender());
                s.setDepartment(updatedStudent.getDepartment());
                s.setEmail(updatedStudent.getEmail());
                s.setMarks(updatedStudent.getMarks());

                return "Student updated successfully";
            }
        }

        return "Student not found";
    }

    // 8. DELETE - Delete student by ID
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        boolean removed = students.removeIf(
                s -> s.getStudentId() == id
        );

        if (removed) {
            return "Student deleted successfully";
        }

        return "Student not found";
    }

    // 9. Count total students
    @GetMapping("/count")
    public int countStudents() {
        return students.size();
    }

    // 10. Display students with marks above 90
    @GetMapping("/above90")
    public List<Student> getStudentsAbove90() {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getMarks() > 90) {
                result.add(s);
            }
        }

        return result;
    }

    // 11. Search by department and gender
    @GetMapping("/search/filter")
    public List<Student> searchByDepartmentAndGender(
            @RequestParam String department,
            @RequestParam String gender) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getDepartment().equalsIgnoreCase(department)
                    && s.getGender().equalsIgnoreCase(gender)) {
                result.add(s);
            }
        }

        return result;
    }

    // 12. Display student with highest marks
    @GetMapping("/topper")
    public Object getTopper() {

        if (students.isEmpty()) {
            return "No students available";
        }

        Student topper = students.get(0);

        for (Student s : students) {
            if (s.getMarks() > topper.getMarks()) {
                topper = s;
            }
        }

        return topper;
    }

    // 13. Calculate average marks
    @GetMapping("/average")
    public double getAverageMarks() {

        if (students.isEmpty()) {
            return 0.0;
        }

        double total = 0;

        for (Student s : students) {
            total += s.getMarks();
        }

        return total / students.size();
    }
}
