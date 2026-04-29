package com.dho.LeBordelDeDho.bll;

import com.dho.LeBordelDeDho.bo.Marque;
import com.dho.LeBordelDeDho.exceptions.BusinessException;
import com.dho.LeBordelDeDho.dal.MarqueDAO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MarqueServiceImpl implements MarqueService {

    private final MarqueDAO marqueDAO;

    public MarqueServiceImpl(MarqueDAO marqueDAO) {
        this.marqueDAO = marqueDAO;
    }

    @Override
    public Marque chercherMarqueParId(long idMarque) {
        return marqueDAO.read(idMarque);
    }

    @Override
    public List<Marque> afficher() {
        return marqueDAO.findAll();
    }

    @Override
    @Transactional(rollbackFor = BusinessException.class)
    public void creer(Marque marque) throws BusinessException {
    	 if (marque == null) {
             throw new BusinessException();
         }
        marqueDAO.create(marque);
    }

    @Override
    @Transactional(rollbackFor = BusinessException.class)
    public void modifier(Marque marque) throws BusinessException {
    	 if (marque == null) {
             throw new BusinessException();
         }
    	marqueDAO.update(marque);
    }

    @Override
    @Transactional(rollbackFor = BusinessException.class)
    public void supprimer(long idMarque) throws BusinessException {
    	 if (idMarque < 1) {
             throw new BusinessException();
         }
    	marqueDAO.delete(idMarque);
    }
}
