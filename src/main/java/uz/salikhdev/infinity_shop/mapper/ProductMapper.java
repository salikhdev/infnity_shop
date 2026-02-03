package uz.salikhdev.infinity_shop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import uz.salikhdev.infinity_shop.dto.request.ProductCreateRequest;
import uz.salikhdev.infinity_shop.dto.response.ProductResponse;
import uz.salikhdev.infinity_shop.entity.product.Product;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "category", ignore = true)
    Product toEntity(ProductCreateRequest request);

    ProductResponse toResponse(Product product);

    List<ProductResponse> toResponse(List<Product> products);
}
