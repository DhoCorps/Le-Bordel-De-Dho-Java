package com.dho.LeBordelDeDho.dal;

import java.util.List;

import com.dho.LeBordelDeDho.bo.Categorie;
import com.dho.LeBordelDeDho.exceptions.BusinessException;

public interface CategorieDAO {
	
	Categorie read(long idCategorie);
	
	Categorie read(String intituleCategorie);
	
	List<Categorie> findAll();
	
	void create(Categorie categorie) throws BusinessException;
	
	void update(Categorie categorie) throws BusinessException;
	
	void delete(long idCategorie) throws BusinessException;
}
