package sn.uasz.api.products.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.uasz.api.products.service.CategorieService;
import sn.uasz.spi.products.CategorieApi;
import sn.uasz.spi.products.CategorieArchiveApi;
import sn.uasz.spi.products.CategoriesApi;
import sn.uasz.spi.products.model.Categorie;

import javax.validation.Valid;
import java.util.List;

@Slf4j
@RestController
public class CategorieController implements CategoriesApi, CategorieApi, CategorieArchiveApi {
    @Autowired
    CategorieService categorieService;

    @PostMapping("/createCategorie")
    @Override
    public ResponseEntity<String> createCategorie(@Valid Categorie categorie) {
        categorieService.createCategorie(categorie);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/deleteCategorieById/{categorieId}")
    @Override
    public ResponseEntity<Void> deleteCategorieById(@PathVariable Long categorieId) {
        categorieService.deleteCategorieById(categorieId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/getAllCategorie")
    @Override
    public ResponseEntity<List<Categorie>> getAllCategories() {
        return new ResponseEntity<>(categorieService.getAllCategorie(),HttpStatus.OK);
    }
    @GetMapping("/getAllCategorieArchive")
    @Override
    public ResponseEntity<List<Categorie>> getAllCategorieByarchive() {
        return new ResponseEntity<>(categorieService.getAllCategorieByarchive(),HttpStatus.OK);
    }

    @GetMapping("/categorie/{categorieId}")
    @Override
    public ResponseEntity<Categorie> getCategorieById(Long categorieId) {
        return new ResponseEntity<>(categorieService.getCategorieById(categorieId),HttpStatus.OK);
    }

    //TODO: update the path
    @PutMapping("/updateCategorie")
    @Override
    public ResponseEntity<Void> updateCategorie(@Valid Categorie categorie) {
        try {
            categorieService.updateCategorie(categorie);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return new ResponseEntity<>(HttpStatus.OK);
    }


}
