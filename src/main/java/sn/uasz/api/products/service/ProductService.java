package sn.uasz.api.products.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import sn.uasz.api.products.model.ProductDto;
import sn.uasz.spi.products.model.Produit;

import javax.validation.Valid;
import java.util.List;

public interface ProductService {
    Produit createProduct(@Valid Produit product);
    void createProductWithArray(List<Produit> list);
    void createProductWithList(List<Produit> list);
    void deleteProductById(Integer integer);
    void deleteProductWithList(List<Produit> product);
    List<Produit> getAllProduct();
    List<Produit> getAllProductByArchive();
    List<Produit> getAllProductByCategorieId(Long categId);
    Produit getProductById( Integer integer);
    List<Produit> getProductByNomLike( String value);
    Produit updateProduit(@Valid Produit product);
    void updateProductWithList(List<Produit> product);

    List<Produit> getAllProductByCategorieIdAndArchive(Long valueOf);

    Produit getProductByIdAndArchive(Integer productIdAndArchive);
}

