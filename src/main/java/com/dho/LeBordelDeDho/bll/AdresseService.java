package com.dho.LeBordelDeDho.bll;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dho.LeBordelDeDho.bo.Adresse;

import com.dho.LeBordelDeDho.exceptions.BusinessException;

@Service
public interface AdresseService {

	Adresse consulterParId(long idAdresse);
	
	Adresse consulterParIdClient(long idClient);
	
	List<Adresse> afficher();
	
	void creer(Adresse adresse) throws BusinessException;
	
	void modifier(Adresse adresse)  throws BusinessException;
	
	void supprimer(long idAdresse)  throws BusinessException;
	
}
