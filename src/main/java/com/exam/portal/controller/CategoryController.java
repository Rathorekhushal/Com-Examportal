package com.exam.portal.controller;

import com.exam.portal.Entities.Category;
import com.exam.portal.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // ── Admin endpoints ──────────────────────────────

    // POST /api/admin/category
    @PostMapping("/api/admin/category")
    public ResponseEntity<Category> addCategory(
            @RequestBody Category category) {
        return ResponseEntity.ok(
            categoryService.addCategory(category));
    }

    // PUT /api/admin/category/{id}
    @PutMapping("/api/admin/category/{id}")
    public ResponseEntity<Category> updateCategory(
            @PathVariable Long id,
            @RequestBody Category category) {
        category.setCid(id);
        return ResponseEntity.ok(
            categoryService.updateCategory(category));
    }

    // DELETE /api/admin/category/{id}
    @DeleteMapping("/api/admin/category/{id}")
    public ResponseEntity<?> deleteCategory(
            @PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.ok("Category deleted!");
    }

    // ── Public/User endpoints ────────────────────────

    // GET /api/user/categories
    @GetMapping("/api/user/categories")
    public ResponseEntity<List<Category>> getAllCategories() {
        return ResponseEntity.ok(
            categoryService.getAllCategories());
    }

    // GET /api/user/category/{id}
    @GetMapping("/api/user/category/{id}")
    public ResponseEntity<Category> getCategoryById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
            categoryService.getCategoryById(id));
    }
}