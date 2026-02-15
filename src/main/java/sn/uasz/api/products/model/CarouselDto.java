package sn.uasz.api.products.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "Carousels")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarouselDto implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    public Long id;

    @Lob
    @Column(columnDefinition = "MEDIUMBLOB")
    public String image;

    public Long produitId;
}

