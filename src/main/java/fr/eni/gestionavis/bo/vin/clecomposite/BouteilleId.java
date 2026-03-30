package fr.eni.gestionavis.bo.vin.clecomposite;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Field;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
//représentation sous forme de chaine de caractères : Serializable
public class BouteilleId implements Serializable {

    @Field(name = "bottle_id")
    private int idBouteille;

    @Field(name = "region_id")
    private int idRegion;

    @Field(name = "color_id")
    private int idCouleur;
}
