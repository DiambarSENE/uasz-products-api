package sn.uasz.api.products.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.uasz.api.products.service.CarouselService;
import sn.uasz.spi.products.ImageApi;
import sn.uasz.spi.products.model.Carousel;

import javax.validation.Valid;

@Slf4j
@RestController
public class ImageController implements ImageApi {

    @Autowired
    private CarouselService carouselService;

    @PostMapping("/addImg")
    @Override
    public ResponseEntity<String> addImageToProduct(@Valid Carousel carousel) {
        carouselService.addImageToProduct(carousel);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
