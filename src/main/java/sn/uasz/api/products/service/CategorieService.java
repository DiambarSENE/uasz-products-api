package sn.uasz.api.products.service;

import sn.uasz.spi.products.model.Categorie;

import java.util.List;

public interface CategorieService {
    void createCategorie(Categorie categorie);

    void deleteCategorieById(Long aLong);

    List<Categorie> getAllCategorie();
    List<Categorie> getAllCategorieByarchive();

    void updateCategorie(Categorie categorie);

    Categorie getCategorieById(Long categorieId);

}
