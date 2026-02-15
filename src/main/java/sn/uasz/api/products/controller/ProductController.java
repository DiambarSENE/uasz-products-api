package sn.uasz.api.products.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.uasz.api.products.service.ProductService;
import sn.uasz.spi.products.ProductArchiveApi;
import sn.uasz.spi.products.ProduitApi;
import sn.uasz.spi.products.ProduitsApi;
import sn.uasz.spi.products.model.Produit;

import javax.validation.Valid;
import java.util.List;

@Slf4j
@RestController
public class ProductController implements ProduitApi, ProduitsApi, ProductArchiveApi {
    @Autowired
    private ProductService productService;

    @PostMapping("/createProduct")
    @Override
    public ResponseEntity<String> createProduct(@Valid Produit produit) {
        productService.createProduct(produit);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @PostMapping("/createProduitWithArray")
    @Override
    public ResponseEntity<Void> createProductWithArray(@Valid List<Produit> list) {
        productService.createProductWithArray(list);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @PostMapping("/createProduitWithList")
    @Override
    public ResponseEntity<Void> createProductWithList(@Valid List<Produit> list) {
        productService.createProductWithList(list);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @DeleteMapping("/deleteProductById/{productId}")
    @Override
    public ResponseEntity<String> deleteProductById(@PathVariable(name = "productId") Integer productId) {
        productService.deleteProductById(productId);
        return new ResponseEntity<>("supprimer avec succes du produit de l'id" + productId, HttpStatus.OK);
    }
    @GetMapping("/getAllProduit")
    @Override
    public ResponseEntity<List<Produit>> getAllProducts() {
        return new ResponseEntity<>(productService.getAllProduct(), HttpStatus.OK);
    }
    @GetMapping("/getAllProduitArchive")
    @Override
    public ResponseEntity<List<Produit>> getAllProductByArchive() {
        return new ResponseEntity<>(productService.getAllProductByArchive(), HttpStatus.OK);
    }
    @GetMapping("/getAllProduit/{categorieId}")
    @Override
    public ResponseEntity<List<Produit>> getAllProductsByIdCategorie(Integer categorieId) {
        return new ResponseEntity<>(productService.getAllProductByCategorieId(Long.valueOf(categorieId)),
                HttpStatus.OK);
    }
    @GetMapping("/getAllProductsByIdCategorieAndArchive/{categorieIdAndArchive}")
    @Override
    public ResponseEntity<List<Produit>> getAllProductsByIdCategorieAndArchive(Integer categorieIdAndArchive) {
        return new ResponseEntity<>(productService.getAllProductByCategorieIdAndArchive(Long.valueOf(categorieIdAndArchive)),
                HttpStatus.OK);
    }

    @GetMapping("/produiId/{productId}")
    @Override
    public ResponseEntity<Produit> getProductById(Integer productId) {
        return new ResponseEntity<>(productService.getProductById(productId), HttpStatus.OK);
    }
    @GetMapping("/getProductByIdAndArchive/{productIdAndArchive}")
    @Override
    public ResponseEntity<Produit> getProductByIdAndArchive(Integer productIdAndArchive) {
        return new ResponseEntity<>(productService.getProductByIdAndArchive(productIdAndArchive), HttpStatus.OK);
    }

    @GetMapping("/produitNom/{productNom}")
    @Override
    public ResponseEntity<List<Produit>> getProductByNom(String productNom) {
        return new ResponseEntity<>(productService.getProductByNomLike(productNom), HttpStatus.OK);
    }

    @PutMapping("/updateProduit")
    @Override
    public ResponseEntity<String> updateProdut(@Valid Produit produit) {
        productService.updateProduit(produit);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/updateProduitWithList")
    @Override
    public ResponseEntity<Void> updateProductWithList(@Valid List<Produit> product) {
        productService.updateProductWithList(product);
        return new ResponseEntity<>(HttpStatus.OK);
    }


}
