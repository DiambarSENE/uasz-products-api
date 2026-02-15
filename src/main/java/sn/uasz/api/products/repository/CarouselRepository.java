package sn.uasz.api.products.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import sn.uasz.api.products.model.CarouselDto;

import java.util.List;

@Repository
public interface CarouselRepository extends CrudRepository<CarouselDto, Long> {
    @Query(value = "SELECT * FROM carousels c WHERE  c.produit_id = ?1", nativeQuery = true)
    List<CarouselDto> findByProduitId(Long valueOf);
}

