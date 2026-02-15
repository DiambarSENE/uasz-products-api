package sn.uasz.api.products.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sn.uasz.api.products.exception.ImpossibleAjouterProduit;
import sn.uasz.api.products.mapper.CarouselMapper;
import sn.uasz.api.products.mapper.CategorieMapper;
import sn.uasz.api.products.mapper.ProductMapper;
import sn.uasz.api.products.model.CarouselDto;
import sn.uasz.api.products.model.CategorieDto;
import sn.uasz.api.products.model.ProductDto;
import sn.uasz.api.products.repository.CarouselRepository;
import sn.uasz.api.products.repository.CategoriesRepository;
import sn.uasz.api.products.repository.ProductRepository;
import sn.uasz.spi.products.model.Carousel;
import sn.uasz.spi.products.model.Produit;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

;

@Slf4j
@Service
public class CarouselServiceImpl implements CarouselService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CarouselMapper carouselMapper;

    @Override
     public void addImageToProduct(Carousel carousel) {
         CarouselDto carouselDto = carouselMapper.map(carousel);
         ProductDto productDto = productRepository.findById(carouselDto.produitId).get();

         productDto.getCarousel().add(carouselDto);
         productRepository.save(productDto);

     }

}