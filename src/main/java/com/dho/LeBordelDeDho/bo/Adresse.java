package com.dho.LeBordelDeDho.bo;

import java.io.Serializable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode
public class Adresse implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private long id_adresse;
	private long id_client;

	@NotBlank(message = "Le numéro de rue est obligatoire")
	@Size(max = 10, message = "Le numéro de rue ne doit pas dépasser 10 caractères")
	private String numero_rue;

	@NotBlank(message = "Le nom de rue est obligatoire")
	@Size(max = 100, message = "Le nom de rue ne doit pas dépasser 100 caractères")
	private String nom_rue;

	@NotBlank(message = "Le code postal est obligatoire")
	@Pattern(regexp = "^[0-9]{5}$", message = "Le code postal doit contenir 5 chiffres")
	private String code_postal;

	@NotBlank(message = "La ville est obligatoire")
	@Size(max = 50, message = "La ville ne doit pas dépasser 50 caractères")
	private String ville;

	@NotBlank(message = "Le pays est obligatoire")
	@Size(max = 50, message = "Le pays ne doit pas dépasser 50 caractères")
	private String pays;
	
	
	public Adresse(long id_client, String numero_rue, String nom_rue, String code_postal, String ville, String pays) {
		super();
		this.id_client = id_client;
		this.numero_rue = numero_rue;
		this.nom_rue = nom_rue;
		this.code_postal = code_postal;
		this.ville = ville;
		this.pays = pays;
	}
	
	
	
}
