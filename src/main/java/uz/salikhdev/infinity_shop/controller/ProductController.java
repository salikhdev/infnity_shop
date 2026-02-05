package uz.salikhdev.infinity_shop.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.salikhdev.infinity_shop.dto.request.ProductCreateRequest;
import uz.salikhdev.infinity_shop.dto.response.ProductResponse;
import uz.salikhdev.infinity_shop.dto.response.SuccessResponse;
import uz.salikhdev.infinity_shop.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Product API")
public class ProductController {

    private final ProductService productService;

    @GetMapping("open/products")
    public ResponseEntity<List<ProductResponse>> getAll() {
        List<ProductResponse> products = productService.getAll();
        return ResponseEntity.ok(products);
    }

    @PostMapping("/products")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponse> getAllCategories(@RequestBody ProductCreateRequest request) {
        productService.create(request);
        return SuccessResponse.created("Prodcut created successfully");
    }

    @PutMapping("/update/{id}/product")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponse> updateProduct(@PathVariable Long id, @RequestBody ProductCreateRequest request) {
        productService.update(request, id);
        return SuccessResponse.created("Prodcut updated successfully");
    }

    @DeleteMapping("/delete/{id}/product")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponse> deleteProduct(@PathVariable Long id) {
        productService.delete(id);
        return SuccessResponse.ok("Prodcut deleted successfully");
    }


}
