package fr.eni.gestionavis.bo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Field;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Client {

    @Id
    @Field(name = "login")
    private String pseudo;

    @Field(name = "quantity_ordered")
    private int quantiteCommandee;
}
