package sn.uasz.api.products.mapper;

import org.mapstruct.Mapper;

import sn.uasz.api.products.model.ProductDto;

import sn.uasz.spi.products.model.Produit;

import java.util.List;

@Mapper(componentModel = "spring", implementationPackage = "<PACKAGE_NAME>.generated")
public interface ProductMapper {
    ProductDto mapperProductToProductDto(Produit product);
    Produit mapperProductDtoToProduct(ProductDto productDto);
    List<Produit> mapperProductListDtoToProductList(List<ProductDto> listProductDto);

}