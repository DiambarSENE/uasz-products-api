package sn.uasz.api.products.model;




import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;


@Entity
@Table(name = "Products")
@Data
@NoArgsConstructor
public class ProductDto implements Serializable {
    @Column(name = "id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @Column(name = "nom", nullable = false)
    public String nom;
    @Column(name = "reference", nullable = false)
    public Long reference;
    @Column(name = "libele", nullable = false)
    public String libele;
    @Column(name = "description")
    public String description;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "categorie_id")
    public CategorieDto categorie;
    @Column(name = "codeBarre")
    public String codeBarre;
    @Column(name = "prixDeRevient")
    public Double prixDeRevient;
    @Column(name = "prixUnitaire", nullable = false)
    public Double prixUnitaire;
    @Column(name = "uniteDetail")
    public String uniteDetail;
    @Column(name = "uniteStock", nullable = false)
    public String uniteStock;
    @Column(name = "nbreArticleUniteStock", nullable = false)
    public Double nbreArticleUniteStock;
    @Column(name = "prixUniteStock", nullable = false)
    public Double prixUniteStock;
    @Lob
    @Column(columnDefinition = "MEDIUMBLOB")
    public String images;
    @JoinColumn(name = "dateCreation")
    public String dateCreation;
    @Column(name = "archive")
    public Boolean archive;
    @OneToMany(fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    @JoinColumn(name="produitId")
    public List<CarouselDto> carousel ;
}