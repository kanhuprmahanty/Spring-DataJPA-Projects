package com.kpm.relationships.controller;

import com.kpm.relationships.entity.*;
import com.kpm.relationships.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RelationshipController {

    private final DepartmentRepository departments;
    private final EmployeeRepository employees;
    private final StudentRepository students;
    private final StudentProfileRepository profiles;
    private final CourseRepository courses;

    public RelationshipController(DepartmentRepository departments,
                                  EmployeeRepository employees,
                                  StudentRepository students,
                                  StudentProfileRepository profiles,
                                  CourseRepository courses) {
        this.departments = departments;
        this.employees = employees;
        this.students = students;
        this.profiles = profiles;
        this.courses = courses;
    }

    @PostMapping("/departments")
    @ResponseStatus(HttpStatus.CREATED)
    public Department createDepartment(@RequestBody Department department) {
        return departments.save(department);
    }

    @GetMapping("/departments")
    public List<Department> getDepartments() {
        return departments.findAll();
    }

    @PostMapping("/employees")
    @ResponseStatus(HttpStatus.CREATED)
    public Employee createEmployee(@RequestBody Employee employee) {
        if (employee.getDepartment() != null && employee.getDepartment().getId() != null) {
            Department department = departments.findById(employee.getDepartment().getId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Department not found"));
            employee.setDepartment(department);
        }
        return employees.save(employee);
    }

    @GetMapping("/employees")
    public List<Employee> getEmployees() {
        return employees.findAll();
    }

    @PostMapping("/students")
    @ResponseStatus(HttpStatus.CREATED)
    public Student createStudent(@RequestBody Student student) {
        return students.save(student);
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        return students.findAll();
    }

    @PostMapping("/students/{studentId}/profile")
    @ResponseStatus(HttpStatus.CREATED)
    public StudentProfile addProfile(@PathVariable Long studentId,
                                     @RequestBody StudentProfile profile) {
        Student student = students.findById(studentId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found"));
        profile.setStudent(student);
        student.setProfile(profile);
        students.save(student);
        return profiles.save(profile);
    }

    @PostMapping("/courses")
    @ResponseStatus(HttpStatus.CREATED)
    public Course createCourse(@RequestBody Course course) {
        return courses.save(course);
    }

    @PostMapping("/students/{studentId}/courses/{courseId}")
    public Student enroll(@PathVariable Long studentId, @PathVariable Long courseId) {
        Student student = students.findById(studentId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found"));
        Course course = courses.findById(courseId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Course not found"));
        student.addCourse(course);
        return students.save(student);
    }
}
