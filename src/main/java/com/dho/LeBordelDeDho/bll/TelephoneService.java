package com.dho.LeBordelDeDho.bll;

import com.dho.LeBordelDeDho.bo.Telephone;
import com.dho.LeBordelDeDho.exceptions.BusinessException;

import java.util.List;

public interface TelephoneService {

Telephone consulterTelephoneParId(long idTelephone);

Telephone consulterTelephoneParIdClient(long idClient);
	
List<Telephone> afficher();

void creer(Telephone telephone) throws BusinessException;
void modifier(Telephone telephone) throws BusinessException;
void supprimer(Telephone telephone) throws BusinessException;
}
