package com.dho.LeBordelDeDho.bll;

import com.dho.LeBordelDeDho.bo.Marque;
import org.springframework.stereotype.Service;

import com.dho.LeBordelDeDho.exceptions.BusinessException;
import java.util.List;

@Service
public interface MarqueService {
    Marque chercherMarqueParId(long idMarque);
    List<Marque> afficher();
    void creer(Marque marque) throws BusinessException;
    void modifier(Marque marque) throws BusinessException;
    void supprimer(long idMarque) throws BusinessException;
}
