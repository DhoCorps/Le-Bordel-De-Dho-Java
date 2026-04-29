package com.dho.LeBordelDeDho.bll;

import com.dho.LeBordelDeDho.bo.Telephone;
import com.dho.LeBordelDeDho.exceptions.BusinessException;
import com.dho.LeBordelDeDho.dal.TelephoneDAO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TelephoneServiceImpl implements TelephoneService {
    
    private final TelephoneDAO telephoneDAO;

    public TelephoneServiceImpl(TelephoneDAO telephoneDAO) {
        this.telephoneDAO = telephoneDAO;
    }

    @Override
    @Transactional(readOnly = true)
    public Telephone consulterTelephoneParId(long idTelephone) {
        return telephoneDAO.read(idTelephone);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Telephone consulterTelephoneParIdClient(long idClient) {
        return telephoneDAO.readByIdCustomer(idClient);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Telephone> afficher() {
        return telephoneDAO.findAll();
    }

    @Override
    @Transactional(rollbackFor = BusinessException.class)
    public void creer(Telephone telephone) throws BusinessException {
        if (telephone == null) {
            throw new BusinessException();
        }
        // Ajoute ici tes règles métier (ex: format du numéro VARCHAR)
        telephoneDAO.create(telephone);
    }

    @Override
    @Transactional(rollbackFor = BusinessException.class)
    public void modifier(Telephone telephone) throws BusinessException {
        if (telephone == null || telephone.getId_telephone() <= 0) {
            throw new BusinessException();
        }
        telephoneDAO.update(telephone);
    }

    @Override
    @Transactional(rollbackFor = BusinessException.class)
    public void supprimer(Telephone telephone) throws BusinessException {
        if (telephone == null) {
            throw new BusinessException();
        }
        telephoneDAO.delete(telephone.getId_telephone());
    }
}