package ua.opnu.labwork4.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork4.dto.category.CategoryCreateRequest;
import ua.opnu.labwork4.dto.category.CategoryResponse;
import ua.opnu.labwork4.dto.category.CategoryUpdateRequest;
import ua.opnu.labwork4.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/categories")
@Tag(
        name = "Категорії",
        description = "Операції для керування категоріями курсів"
)
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @Operation(
            summary = "Створити категорію",
            description = "Створює нову категорію курсів."
    )

    @PostMapping
    public ResponseEntity<CategoryResponse> createCategory(
            @Valid @RequestBody CategoryCreateRequest request
    ) {
        return ResponseEntity.ok(categoryService.create(request));
    }

    @Operation(
            summary = "Отримати всі категорії",
            description = "Повертає список усіх категорій."
    )

    @GetMapping
    public ResponseEntity<List<CategoryResponse>> getAllCategories() {
        return ResponseEntity.ok(categoryService.findAll());
    }

    @Operation(
            summary = "Отримати категорію за ID",
            description = "Повертає інформацію про категорію за її ідентифікатором."
    )

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse> getCategory(@PathVariable Long id) {
        return ResponseEntity.ok(categoryService.findById(id));
    }

    @Operation(
            summary = "Оновити категорію",
            description = "Оновлює дані категорії за її ID."
    )

    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponse> updateCategory(
            @PathVariable Long id,
            @Valid @RequestBody CategoryUpdateRequest request
    ) {
        return ResponseEntity.ok(categoryService.update(id, request));
    }

    @Operation(
            summary = "Видалити категорію",
            description = "Видаляє категорію із системи."
    )

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long id) {
        categoryService.delete(id);
        return ResponseEntity.ok("Category deleted");
    }

    @Operation(
            summary = "Отримати курси категорії",
            description = "Повертає список курсів, що належать до категорії."
    )

    @PostMapping("/courses/{id}/categories/{categoryId}")
    public ResponseEntity<String> addCategoryToCourse(
            @PathVariable Long id,
            @PathVariable Long categoryId
    ) {
        return ResponseEntity.ok("Category added to course");
    }

    @DeleteMapping("/courses/{id}/categories/{categoryId}")
    public ResponseEntity<String> removeCategoryFromCourse(
            @PathVariable Long id,
            @PathVariable Long categoryId
    ) {
        return ResponseEntity.ok("Category removed from course");
    }
}