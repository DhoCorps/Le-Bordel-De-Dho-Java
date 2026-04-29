package com.dho.LeBordelDeDho.bo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode
public class Telephone implements Serializable {
    private static final long serialVersionUID = 1L;

    @NotBlank(message = "Le numéro de téléphone est obligatoire")
    @Pattern(regexp = "^[0-9]{10}$", message = "Le numéro de téléphone doit contenir 10 chiffres")
    private String number;
    private long id_telephone;
    private long id_client;

    public Telephone(String number,long id_client) {
        this.number = number;
        this.id_client = id_client;
    }

}   
