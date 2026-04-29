package com.dho.LeBordelDeDho.bll;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.dho.LeBordelDeDho.bo.Adresse;
import com.dho.LeBordelDeDho.dal.AdresseDAO;
import com.dho.LeBordelDeDho.exceptions.BusinessException;

public class AdresseServiceImpl implements AdresseService {

	private AdresseDAO adresseDAO;
	
	public AdresseServiceImpl(AdresseDAO adresseDAO) {
		super();
		this.adresseDAO = adresseDAO;
	}

	@Override
	public Adresse consulterParId(long idAdresse) {
		if(idAdresse > 0) {
			return adresseDAO.read(idAdresse);
		}
		return null;
	}

	@Override
	public Adresse consulterParIdClient(long idClient) {
		if(idClient > 0) {
			return adresseDAO.readByCustomer(idClient);
		}
		return null;
	}

	@Override
	public List<Adresse> afficher() {
		return adresseDAO.findAll();
	}

	@Override
    @Transactional(rollbackFor = BusinessException.class)
	public void creer(Adresse adresse) throws BusinessException {
		
		 if (adresse == null) {
	            throw new BusinessException();
	     }
		
		adresseDAO.create(adresse);

	}

	@Override
    @Transactional(rollbackFor = BusinessException.class)
	public void modifier(Adresse adresse) throws BusinessException {
		
		 if (adresse == null) {
	            throw new BusinessException();
	     }
		
		adresseDAO.update(adresse);

	}

	@Override
    @Transactional(rollbackFor = BusinessException.class)
	public void supprimer(long idAdresse) throws BusinessException {
		
		 if (idAdresse < 1) {
	            throw new BusinessException();
	     }
		
		adresseDAO.delete(idAdresse);

	}

}
