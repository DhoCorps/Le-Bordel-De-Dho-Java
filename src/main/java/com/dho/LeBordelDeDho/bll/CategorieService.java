package com.dho.LeBordelDeDho.bll;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dho.LeBordelDeDho.bo.Categorie;
import com.dho.LeBordelDeDho.exceptions.BusinessException;

@Service
public interface CategorieService {

	Categorie chercherParId(long idCategorie);
	
	Categorie chercherParIntitule(String intituleCategorie);
	
	List<Categorie> afficher();
	
	void creer(Categorie categorie) throws BusinessException;
	
	void modifier(Categorie categorie)  throws BusinessException;
	
	void supprimer(long idCategorie)  throws BusinessException;
	
}
