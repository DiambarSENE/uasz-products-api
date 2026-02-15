package sn.uasz.api.products.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

@Entity
@Table(name = "Categories")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategorieDto implements Serializable {

    @Column(name = "id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "nom", nullable = false)
    public String nom;

    @Lob
    @Column(columnDefinition = "MEDIUMBLOB")
    public String images;

    @Column(name = "archive")
    public Boolean archive;

    @Column(name = "dateCreation")
    public String dateCreation;

    @OneToMany(
            mappedBy = "categorie"
    )
    public List<ProductDto> products;

}