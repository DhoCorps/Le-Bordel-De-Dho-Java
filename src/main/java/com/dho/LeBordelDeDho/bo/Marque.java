package com.dho.LeBordelDeDho.bo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode
public class Marque implements Serializable {
    private static final long serialVersionUID = 1L;
    private long id_marque;

    @NotBlank(message = "Le nom de la marque est obligatoire")
    @Size(max = 50, message = "Le nom ne doit pas dépasser 50 caractères")
    private String nom_marque;

    @NotBlank(message = "La description est obligatoire")
    @Size(max = 255, message = "La description ne doit pas dépasser 255 caractères")
    private String description_marque;

    @NotBlank(message = "L''URL du logo est obligatoire")
    private String url_logo_marque;

    public Marque(String nom_marque,String description_marque,String url_logo_marque) {
        this.nom_marque = nom_marque;
        this.description_marque = description_marque;
        this.url_logo_marque = url_logo_marque;
    }
}
