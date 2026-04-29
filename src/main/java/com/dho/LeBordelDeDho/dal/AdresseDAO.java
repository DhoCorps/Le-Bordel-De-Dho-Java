package com.dho.LeBordelDeDho.dal;

import java.util.List;

import com.dho.LeBordelDeDho.bo.Adresse;
import com.dho.LeBordelDeDho.exceptions.BusinessException;

public interface AdresseDAO {
	
	Adresse read(long idAdresse);
	
	Adresse readByCustomer(long idClient);
	
	List<Adresse> findAll();
	
	void create(Adresse adresse) throws BusinessException;
	
	void update(Adresse adresse) throws BusinessException;
	
	void delete(long idAdresse) throws BusinessException;
}
