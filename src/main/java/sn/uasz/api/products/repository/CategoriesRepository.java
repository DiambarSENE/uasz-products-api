package sn.uasz.api.products.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import sn.uasz.api.products.model.CategorieDto;

import java.util.List;

@Repository
public interface CategoriesRepository extends CrudRepository<CategorieDto, Long> {
    @Query(value = "SELECT * FROM categories c WHERE c.id = ?1", nativeQuery = true)
    CategorieDto findByIde(Long categorie);
    @Query(value = "SELECT * FROM categories c WHERE c.nom = ?1", nativeQuery = true)
    CategorieDto findByNom(String nom);

    @Query(value = "SELECT * FROM categories c WHERE c.archive = '1'", nativeQuery = true)
    List<CategorieDto> findByArchive();
}
