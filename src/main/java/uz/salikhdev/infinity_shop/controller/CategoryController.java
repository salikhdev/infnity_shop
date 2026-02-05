package uz.salikhdev.infinity_shop.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import uz.salikhdev.infinity_shop.dto.request.CategoryRequest;
import uz.salikhdev.infinity_shop.dto.response.CategoryResponse;
import uz.salikhdev.infinity_shop.dto.response.SuccessResponse;
import uz.salikhdev.infinity_shop.service.CategoryService;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Category API")
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("open/categories")
    public ResponseEntity<List<CategoryResponse>> getAllCategories(
            @RequestParam(defaultValue = "ASC", required = false) String sortDir
    ) {
        List<CategoryResponse> categories = categoryService.getAll(sortDir);
        return ResponseEntity.ok(categories);
    }

    @PostMapping("/categories")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponse> getAllCategories(@RequestBody CategoryRequest request) {
        categoryService.createCategory(request);
        return SuccessResponse.created("Category created successfully");
    }

    @DeleteMapping("/categories/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponse> deleteAllCategories(@PathVariable Long id) {
        categoryService.deleteById(id);
        return SuccessResponse.created("Category deleted successfully");
    }

    @PatchMapping("/categories/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponse> updateAllCategories(@PathVariable Long id, @RequestBody CategoryRequest request) {
        categoryService.updateCategory(id, request);
        return SuccessResponse.created("Category updated successfully");
    }
}
