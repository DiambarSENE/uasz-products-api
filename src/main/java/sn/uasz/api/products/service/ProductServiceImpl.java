package sn.uasz.api.products.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sn.uasz.api.products.exception.ImpossibleAjouterProduit;
import sn.uasz.api.products.mapper.ProductMapper;

import sn.uasz.api.products.model.CarouselDto;
import sn.uasz.api.products.model.CategorieDto;
import sn.uasz.api.products.model.ProductDto;
import sn.uasz.api.products.repository.CarouselRepository;
import sn.uasz.api.products.repository.CategoriesRepository;
import sn.uasz.api.products.repository.ProductRepository;;
import sn.uasz.spi.products.model.Produit;

import javax.validation.Valid;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Slf4j
@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private CategoriesRepository categoriesRepository;
    @Autowired
    private CarouselRepository carouselRepository;
     @Override
    public Produit createProduct(@Valid Produit produit) {
        ProductDto productDto = productMapper.mapperProductToProductDto(produit);
        CategorieDto categorieDto = categoriesRepository.findByNom(produit.getCategories());
        if (categorieDto == null) {
            throw new ImpossibleAjouterProduit("Categorie n'existe pas dans votre bd" + produit.getCategories());
        }
        if (produit.getArchive() == null){
            productDto.setArchive(false);
        }
        productDto.setCategorie(categorieDto);
        productDto.setDateCreation(asString(new Date()));
        ProductDto product1 = productRepository.save(productDto);
        return productMapper.mapperProductDtoToProduct(product1);

    }
    private String asString(Date date) {
        return date != null ? new SimpleDateFormat( "yyyy-MM-dd" )
                .format( date ) : null;
    }
    @Override
    public void createProductWithArray(List<Produit> list) {
        for (Produit product : list) {
            ProductDto productDto = productMapper.mapperProductToProductDto(product);
            CategorieDto categorieDto = categoriesRepository.findByNom(productDto.getCategorie().getNom());
            productDto.setCategorie(categorieDto);
            productRepository.save(productDto);
        }
    }
    @Override
    public void createProductWithList(List<Produit> list) {
        for (Produit product : list) {
            ProductDto productDto = productMapper.mapperProductToProductDto(product);
            CategorieDto categorieDto = categoriesRepository.findByNom(productDto.getCategorie().getNom());
            productDto.setCategorie(categorieDto);
            productRepository.save(productDto);
        }
    }
    @Override
    public void deleteProductById(Integer integer) {
        productRepository.deleteById(Long.valueOf(integer));
    }
    @Override
    public void deleteProductWithList(List<Produit> product) {
        for (Produit product1 : product) {
            ProductDto productDto = productRepository.findByProductId(Long.valueOf(product1.getId()));
            productRepository.delete(productDto);
        }
    }
   @Override
    public List<Produit> getAllProduct() {
        //List<ProductDto> productDtoList = (List<ProductDto>) productRepository.findAll();
        List<ProductDto> productDtoList = productRepository.findAll();
        return productMapper.mapperProductListDtoToProductList(productDtoList);
    }
    @Override
    public List<Produit> getAllProductByArchive() {
        List<ProductDto> productDtoList = productRepository.findByArchive();
        return productMapper.mapperProductListDtoToProductList(productDtoList);
    }
    @Override
    public List<Produit> getAllProductByCategorieId(Long cateId) {
        List<ProductDto> productDtoList = productRepository.findProductByCategorieId(cateId);
        return  productMapper.mapperProductListDtoToProductList(productDtoList);

    }
    @Override
    public Produit getProductById(Integer integer) {
        ProductDto productDto = productRepository.findByProductId(Long.valueOf(integer));
        return productMapper.mapperProductDtoToProduct(productDto);

    }
    @Override
    public List<Produit> getProductByNomLike(String value) {
        List<ProductDto> productDto = productRepository.findByNomContainingIgnoreCase(value);
        return productMapper.mapperProductListDtoToProductList(productDto);

    }
    @Override
    public Produit updateProduit(Produit product) {

        validatProducts(product);

        ProductDto productDto = productRepository.findByProductId(Long.valueOf(product.getId()));
        CategorieDto categorieDto = categoriesRepository.findByNom(product.getCategories());
        if (categorieDto == null){
             categorieDto = categoriesRepository.findByNom(productDto.getCategorie().getNom());
        }
        productDto.setCategorie(categorieDto);

       if (product.getImages() != null){
           productDto.setImages(product.getImages());
        }

        List<CarouselDto> carouselDto1 = carouselRepository.findByProduitId(Long.valueOf(product.getId()));
        for (CarouselDto carouselDto : carouselDto1){
            productDto.getCarousel().add(carouselDto);
       }

        productDto.setNom(product.getNom());
        productDto.setDescription(product.getDescription());
        if (product.getArchive() == null){
            productDto.setArchive(false);
        }else {
            productDto.setArchive(product.getArchive());
        }
        productDto.setLibele(product.getLibele());
        productDto.setCodeBarre(product.getCodeBarre());
        productDto.setNbreArticleUniteStock(product.getNbreArticleUniteStock());
        productDto.setPrixDeRevient(product.getPrixDeRevient());
        productDto.setDateCreation(asString(new Date()));
        productDto.setPrixUnitaire(product.getPrixUnitaire());
        productDto.setPrixUniteStock(product.getPrixUniteStock());
        productDto.setReference(Long.valueOf(product.getReference()));
        ProductDto prod = productRepository.save(productDto);
        return productMapper.mapperProductDtoToProduct(prod);
    }

    @Override
    public void updateProductWithList(List<Produit> produit) {
        for (Produit product : produit) {

            ProductDto productDto = productRepository.findByProductId(Long.valueOf(product.getId()));
            CategorieDto categorieDto = categoriesRepository.findByNom(product.getCategorie().getNom());

            productDto.setCategorie(categorieDto);
            productDto.setNom(product.getNom());
            productDto.setImages(product.getImages());
            productDto.setDescription(product.getDescription());
            productDto.setArchive(product.getArchive());
            productDto.setLibele(product.getLibele());
            productDto.setCodeBarre(product.getCodeBarre());
            productDto.setNbreArticleUniteStock(product.getNbreArticleUniteStock());
            productDto.setPrixDeRevient(product.getPrixDeRevient());
            productDto.setPrixUnitaire(product.getPrixUnitaire());
            productDto.setPrixUniteStock(product.getPrixUniteStock());;
            productDto.setReference(Long.valueOf(product.getReference()));
            productDto.setDateCreation(asString(new Date()));
         //   ProductDto produitDto = productMapper.mapperProductToProductDto(product);
            productRepository.save(productDto);
        }

    }

    @Override
    public List<Produit> getAllProductByCategorieIdAndArchive(Long valueOf) {
        List<ProductDto> productDtoList = productRepository.findProductByCategorieIdAndArchive(valueOf);
        return  productMapper.mapperProductListDtoToProductList(productDtoList);
    }

    @Override
    public Produit getProductByIdAndArchive(Integer productIdAndArchive) {
        ProductDto productDto = productRepository.findByProductIdAndArchive(Long.valueOf(productIdAndArchive));
        return productMapper.mapperProductDtoToProduct(productDto);
    }

    private void validatProducts(Produit produit) {
        // TODO: validate if the product is not null and meet all the needs
        if(produit == null){
            throw new ImpossibleAjouterProduit("Le produit ne doit pas etre null");
        }
    }

    private void validatProductDto(ProductDto productDto) {
        // TODO: validate if the product is not null and meet all the needs
        if(productDto == null){
            throw new ImpossibleAjouterProduit("Le productDto ne doit pas etre null");
        }
    }
}