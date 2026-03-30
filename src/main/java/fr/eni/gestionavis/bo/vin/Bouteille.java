package fr.eni.gestionavis.bo.vin;

import fr.eni.gestionavis.bo.vin.clecomposite.BouteilleId;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder

@Document(collection = "bottles")
public class Bouteille {

    @Id
    private BouteilleId bouteilleId;

    @Field(name = "name")
    private String nom;
}
