package com.dho.LeBordelDeDho.bll;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dho.LeBordelDeDho.bo.Categorie;
import com.dho.LeBordelDeDho.dal.CategorieDAO;
import com.dho.LeBordelDeDho.exceptions.BusinessException;

@Service
public class CategorieServiceImpl implements CategorieService {

	CategorieDAO categorieDAO;
	
	public CategorieServiceImpl(CategorieDAO categorieDAO) {
		super();
		this.categorieDAO = categorieDAO;
	}

	@Override
	public Categorie chercherParId(long idCategorie) {
		if(idCategorie > 0) {
			return categorieDAO.read(idCategorie);
		}
		return null;
	}
	
	@Override
	public Categorie chercherParIntitule(String intituleCategorie) {
		if(intituleCategorie != null) {
			return categorieDAO.read(intituleCategorie);
		}
		return null;
	}
	
	@Override
	public List<Categorie> afficher() {
		// TODO Auto-generated method stub
		return categorieDAO.findAll();
	}

	@Override
    @Transactional(rollbackFor = BusinessException.class)
	public void creer(Categorie categorie) throws BusinessException  {
		
		if (categorie == null) {
            throw new BusinessException();
        }
		
		categorieDAO.create(categorie);

	}

	@Override
    @Transactional(rollbackFor = BusinessException.class)
	public void modifier(Categorie categorie) throws BusinessException {
		
		 if (categorie == null) {
			 throw new BusinessException();
	      }
		
		categorieDAO.update(categorie);

	}

	@Override
    @Transactional(rollbackFor = BusinessException.class)
	public void supprimer(long idCategorie) throws BusinessException {
		
		 if (idCategorie < 1) {
	            throw new BusinessException();
	        }
		
		categorieDAO.delete(idCategorie);

	}

}
