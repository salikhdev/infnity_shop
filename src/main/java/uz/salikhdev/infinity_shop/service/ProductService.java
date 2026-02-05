package uz.salikhdev.infinity_shop.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import uz.salikhdev.infinity_shop.dto.request.ProductCreateRequest;
import uz.salikhdev.infinity_shop.dto.response.ProductResponse;
import uz.salikhdev.infinity_shop.entity.product.Category;
import uz.salikhdev.infinity_shop.entity.product.Product;
import uz.salikhdev.infinity_shop.exceptions.NotFoundException;
import uz.salikhdev.infinity_shop.mapper.ProductMapper;
import uz.salikhdev.infinity_shop.repositroy.CategoryRepository;
import uz.salikhdev.infinity_shop.repositroy.ProductRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductMapper productMapper;
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;


    public void create(ProductCreateRequest request) {
        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new NotFoundException("Category not found with id: " + request.categoryId()));
        Product product = productMapper.toEntity(request);
        product.setCategory(category);
        productRepository.save(product);
    }

    public List<ProductResponse> getAll() {
        Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
        List<Product> products = productRepository.findAll(sort);
        return productMapper.toResponse(products);
    }
    public void update(ProductCreateRequest request, Long id) {
        productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found with id: " + id));

        Product product = productMapper.toEntity(request);
        productRepository.save(product);

    }
    public void delete(Long id) {
        productRepository.deleteById(id);
    }

    public ProductResponse getById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found with id: " + id));
        return productMapper.toResponse(product);
    }
}
