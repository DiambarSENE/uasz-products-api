package sn.uasz.api.products.mapper;

import org.mapstruct.Mapper;
import sn.uasz.api.products.model.CarouselDto;
import sn.uasz.spi.products.model.Carousel;


@Mapper(componentModel = "spring", implementationPackage = "<PACKAGE_NAME>.generated")
public interface CarouselMapper {

    CarouselDto map(Carousel carousel);
    Carousel map(CarouselDto carousel);

}