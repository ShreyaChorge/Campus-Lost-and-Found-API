package com.campus.lostfound.admin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.campus.lostfound.entity.Item;
import com.campus.lostfound.repository.ItemRepository;
import com.campus.lostfound.user.Student;
import com.campus.lostfound.user.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final StudentRepository studentRepository;
    private final ItemRepository itemRepository;

    public AdminController(StudentRepository studentRepository,
                           ItemRepository itemRepository) {

        this.studentRepository = studentRepository;
        this.itemRepository = itemRepository;
    }

    // Admin Dashboard
    @GetMapping("/dashboard")
    public String adminDashboard() {

        return "Welcome to Campus Lost & Found Admin Dashboard!";
    }

    // View All Registered Students
    @GetMapping("/students")
    public List<Map<String, Object>> getAllStudents() {

        List<Student> students = studentRepository.findAll();

        List<Map<String, Object>> response = new ArrayList<>();

        for (Student student : students) {

            Map<String, Object> studentData = new HashMap<>();

            studentData.put("id", student.getId());
            studentData.put("name", student.getName());
            studentData.put("email", student.getEmail());
            studentData.put("role", student.getRole());

            response.add(studentData);
        }

        return response;
    }

    // View All Reported Items
    @GetMapping("/items")
    public List<Item> getAllItems() {

        return itemRepository.findAll();
    }
    
    @DeleteMapping("/items/{id}")
    public ResponseEntity<String> deleteItem(@PathVariable Long id) {

        if (!itemRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        itemRepository.deleteById(id);

        return ResponseEntity.ok("Item deleted successfully by Admin!");
    }
    
 // View Item Details by ID
    @GetMapping("/items/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable Long id) {

        return itemRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}