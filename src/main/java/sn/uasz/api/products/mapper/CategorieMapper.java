package sn.uasz.api.products.mapper;

import org.mapstruct.Mapper;
import sn.uasz.api.products.model.CategorieDto;
import sn.uasz.spi.products.model.Categorie;

import java.util.List;

@Mapper(componentModel = "spring", implementationPackage = "<PACKAGE_NAME>.generated")
public interface CategorieMapper {
    CategorieDto mapperCategorieToCategorieDto(Categorie categorie);
    Categorie mapperCategorieDtoToCategorie(CategorieDto categorieDto);
    List<Categorie> mapperCategorieListDtoToCategorieList(List<CategorieDto> listCategorieDto);
}
