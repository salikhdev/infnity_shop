package uz.salikhdev.infinity_shop.mapper;

import org.mapstruct.Mapper;
import uz.salikhdev.infinity_shop.dto.request.CategoryRequest;
import uz.salikhdev.infinity_shop.dto.response.CategoryResponse;
import uz.salikhdev.infinity_shop.entity.product.Category;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    Category toEntity(CategoryRequest request);

    CategoryResponse toResponse(Category category);

    List<CategoryResponse> toResponse(List<Category> categories);

}
