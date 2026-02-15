package sn.uasz.api.products.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sn.uasz.api.products.model.CategorieDto;
import sn.uasz.api.products.model.ProductDto;

import javax.validation.constraints.NotNull;
import java.util.List;

@Repository
public interface ProductRepository extends CrudRepository<ProductDto, Long> {
    @Query(value = "SELECT * FROM products p ORDER BY p.images != 'null' DESC", nativeQuery = true)
    List<ProductDto> findAll();
    @Query(value = "SELECT * FROM products p WHERE  p.id = ?1 ", nativeQuery = true)
    ProductDto findByProductId(Long valueOf);
    @Query(value = "SELECT * FROM products p WHERE  p.categorie_id = ?1 ORDER BY p.images != 'null' DESC", nativeQuery = true)
    List<ProductDto> findProductByCategorieId(Long categId);

    @Query(value = "SELECT * FROM products p WHERE  p.id = ?1 AND p.archive = '1'", nativeQuery = true)
    ProductDto findByProductIdAndArchive(Long valueOf);
    @Query(value = "SELECT * FROM products p WHERE  p.categorie_id = ?1 AND p.archive = '1' ORDER BY p.images != 'null' DESC", nativeQuery = true)
    List<ProductDto> findProductByCategorieIdAndArchive(Long categId);
    List<ProductDto> findByNomContainingIgnoreCase(String nom);
    @Query(value = "SELECT * FROM products p WHERE p.archive = '1' ORDER BY p.images != 'null' DESC", nativeQuery = true)
    List<ProductDto> findByArchive();

}