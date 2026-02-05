package uz.salikhdev.infinity_shop.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import uz.salikhdev.infinity_shop.dto.request.CategoryRequest;
import uz.salikhdev.infinity_shop.dto.response.CategoryResponse;
import uz.salikhdev.infinity_shop.entity.product.Category;
import uz.salikhdev.infinity_shop.exceptions.NotFoundException;
import uz.salikhdev.infinity_shop.mapper.CategoryMapper;
import uz.salikhdev.infinity_shop.repositroy.CategoryRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryMapper categoryMapper;
    private final CategoryRepository categoryRepository;

    public void createCategory(CategoryRequest request) {

        if (categoryRepository.existsByName(request.name())) {
            throw new RuntimeException("Category with name " + request.name() + " already exists");
        }

        Category category = categoryMapper.toEntity(request);

        Optional<Integer> optOrder = categoryRepository.findMaxOrderIndex();

        if (optOrder.isPresent()) {
            category.setOrderIndex(optOrder.get() + 1);
        } else {
            category.setOrderIndex(1);
        }

        categoryRepository.save(category);
    }

    public List<CategoryResponse> getAll(String sorDir) {
        Sort sort = Sort.by(Sort.Direction.fromString(sorDir), "orderIndex");
        List<Category> categories = categoryRepository.findAll(sort);
        return categoryMapper.toResponse(categories);
    }

    public CategoryResponse getById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category with id " + id + " not found"));
        return categoryMapper.toResponse(category);
    }

    public void deleteById(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new NotFoundException("Category with id " + id + " not found");
        }
        categoryRepository.deleteById(id);
    }
    public  CategoryResponse updateCategory(Long id, CategoryRequest request) {
        categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category with id " + id + " not found"));
        if (categoryRepository.existsByName(request.name())) {
            throw new RuntimeException("Category with name " + request.name() + " already exists");


        }
        Category category = categoryMapper.toEntity(request);
        Optional<Integer> optOrder = categoryRepository.findMaxOrderIndex();
        if (optOrder.isPresent()) {
            category.setOrderIndex(optOrder.get() + 1);

        }
        categoryRepository.save(category);
        return categoryMapper.toResponse(category);
    }


}
