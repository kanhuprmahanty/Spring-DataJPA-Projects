package com.kpm.repositoryinterfaces.controller;

import com.kpm.repositoryinterfaces.entity.*;
import com.kpm.repositoryinterfaces.repository.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RepositoryDemoController {

    private final StudentRepository students;
    private final BookRepository books;
    private final CourseRepository courses;
    private final CourseCommandRepository courseCommands;
    private final ProductRepository products;

    public RepositoryDemoController(StudentRepository students,
                                    BookRepository books,
                                    CourseRepository courses,
                                    CourseCommandRepository courseCommands,
                                    ProductRepository products) {
        this.students = students;
        this.books = books;
        this.courses = courses;
        this.courseCommands = courseCommands;
        this.products = products;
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

    @GetMapping("/students/{id}")
    public Student getStudent(@PathVariable Long id) {
        return students.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    @DeleteMapping("/students/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable Long id) {
        students.deleteById(id);
    }

    @GetMapping("/students/search")
    public List<Student> searchStudents(@RequestParam String name) {
        return students.searchByName(name);
    }

    @PostMapping("/books")
    @ResponseStatus(HttpStatus.CREATED)
    public Book createBook(@RequestBody Book book) {
        return books.save(book);
    }

    @GetMapping("/books")
    public List<Book> getBooks() {
        return (List<Book>) books.findAll();
    }

    @GetMapping("/books/{id}")
    public Book getBook(@PathVariable Long id) {
        return books.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found"));
    }

    @DeleteMapping("/books/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBook(@PathVariable Long id) {
        books.deleteById(id);
    }

    @PostMapping("/courses")
    @ResponseStatus(HttpStatus.CREATED)
    public Course createCourse(@RequestBody Course course) {
        return courseCommands.save(course);
    }

    @GetMapping("/courses")
    public Page<Course> getCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        Sort sort = "desc".equalsIgnoreCase(direction)
                ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        return courses.findAll(PageRequest.of(page, size, sort));
    }

    @PostMapping("/products")
    @ResponseStatus(HttpStatus.CREATED)
    public Product createProduct(@RequestBody Product product) {
        return products.save(product);
    }

    @GetMapping("/products")
    public List<Product> getProducts() {
        return products.findAll();
    }

    @GetMapping("/products/{id}")
    public Product getProduct(@PathVariable Long id) {
        return products.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
    }
}
