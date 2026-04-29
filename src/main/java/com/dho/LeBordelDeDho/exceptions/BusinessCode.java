package com.dho.LeBordelDeDho.exceptions;

import lombok.Getter;

/**
 * Liste centralisée des codes d'erreurs métier de la Filmothèque.
 * Les codes suivent une convention de nommage pour faciliter l'i18n.
 */
@Getter
public enum BusinessCode {

	// --- VALIDATIONS GENRE & PARTICIPANTS ---
	VALIDATION_CATEGORIE_NULL("validation.categorie.null"),
	VALIDATION_CATEGORIE_INCONNU("validation.categorie.id.inconnu"),
	VALIDATION_CATEGORIE_EXIST("validation.categorie.exist"),
	
	VALIDATION_MARQUE_NULL("validation.marque.null"),
	VALIDATION_MARQUE_INCONNU("validation.marque.id.inconnu"),
	VALIDATION_MARQUE_EXIST("validation.marque.exist"),  

	VALIDATION_TELEPHONE_NULL("validation.telephone.null"),
	VALIDATION_TELEPHONE_INCONNU("validation.telephone.id.inconnu"),
	VALIDATION_TELEPHONE_EXIST("validation.telephone.exist"),
	
	VALIDATION_ADRESSE_NULL("validation.adresse.null"),
	VALIDATION_ADRESSE_INCONNU("validation.adresse.id.inconnu"),
	VALIDATION_ADRESSE_EXIST("validation.adresse.exist"); 
	
	private final String messageKey;

	/**
	 * Constructeur de l'énumération liant le code à sa clé i18n.
	 */
	BusinessCode(String messageKey) {
		this.messageKey = messageKey;
	}

	// 🛠️ SABOTAGE REDONDANT RÉPARÉ : La méthode 'getMessageKey' est générée automatiquement par @Getter de Lombok.
}