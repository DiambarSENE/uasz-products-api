package sn.uasz.api.products.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sn.uasz.api.products.mapper.CategorieMapper;
import sn.uasz.api.products.model.CategorieDto;
import sn.uasz.api.products.repository.CategoriesRepository;
import sn.uasz.spi.products.model.Categorie;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class CategorieServiceImpl implements CategorieService {

    @Autowired
    private CategoriesRepository categoriesRepository;
    @Autowired
    private CategorieMapper categorieMapper;

    @Override
    public void createCategorie(Categorie categorie) {
        CategorieDto categorieDto = categorieMapper.mapperCategorieToCategorieDto(categorie);
        categorieDto.setDateCreation(asString(new Date()));
        if (categorie.getArchive()==null){
            categorieDto.setArchive(false);
        }
        categoriesRepository.save(categorieDto);
    }
    private String asString(Date date) {
        return date != null ? new SimpleDateFormat( "yyyy-MM-dd" )
                .format( date ) : null;
    }
    @Override
    public void deleteCategorieById(Long aLong) {
        categoriesRepository.deleteById(aLong);
    }

    @Override
    public List<Categorie> getAllCategorie() {
        List<CategorieDto> categorieDtoList = (List<CategorieDto>) categoriesRepository.findAll();
        return categorieMapper.mapperCategorieListDtoToCategorieList(categorieDtoList);
    }
    @Override
    public List<Categorie> getAllCategorieByarchive() {
        List<CategorieDto> categorieDtoList = categoriesRepository.findByArchive();
        return categorieMapper.mapperCategorieListDtoToCategorieList(categorieDtoList);
    }
    @Override
    public Categorie getCategorieById(Long categorieId) {
        CategorieDto categorieDto = categoriesRepository.findByIde(categorieId);
        return categorieMapper.mapperCategorieDtoToCategorie(categorieDto);
    }


    @Override
    public void updateCategorie(Categorie categorie) {
        if (categorie == null) {
            try {
                throw new Exception();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        CategorieDto categorieDto = categoriesRepository.findById(Long.valueOf(categorie.getId())).orElse(null);
        if (categorieDto != null) {
            if (categorie.getImages() != null){
                categorieDto.setImages(categorie.getImages());
            }
            categorieDto.setNom(categorie.getNom());
            if (categorie.getArchive()==null){
                categorieDto.setArchive(false);
            }else {
                categorieDto.setArchive(categorie.getArchive());
            }
            categorieDto.setDateCreation(asString(new Date()));
            categoriesRepository.save(categorieDto);
        }

    }
}