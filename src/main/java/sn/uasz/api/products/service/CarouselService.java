package sn.uasz.api.products.service;

import sn.uasz.api.products.model.CarouselDto;
import sn.uasz.spi.products.model.Carousel;


public interface CarouselService {
    void addImageToProduct(Carousel carousel);
}


