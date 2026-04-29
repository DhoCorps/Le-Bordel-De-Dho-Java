package com.dho.LeBordelDeDho.dal;

import com.dho.LeBordelDeDho.bo.Marque;
import com.dho.LeBordelDeDho.exceptions.BusinessException;

import java.util.List;

public interface MarqueDAO {

    Marque read(long idMarque);
    Marque read(String intituleMarque);
    List<Marque> findAll();
    void create(Marque marque) throws BusinessException;
    void update(Marque marque) throws BusinessException;
    void delete(long idMarque) throws BusinessException;
}
