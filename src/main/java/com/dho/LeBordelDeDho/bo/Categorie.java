package com.dho.LeBordelDeDho.bo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Categorie implements Serializable {
    private static final long serialVersionUID = 1L;
    private long id_categorie;

    @NotBlank(message = "L''intitulé de la catégorie est obligatoire")
    @Size(max = 50, message = "L''intitulé ne doit pas dépasser 50 caractères")
    private String intitule_categorie;

    @NotBlank(message = "La description est obligatoire")
    @Size(max = 255, message = "La description ne doit pas dépasser 255 caractères")
    private String description_categorie;

    @NotBlank(message = "L''URL de la photo est obligatoire")
    private String url_photo_categorie;
}
