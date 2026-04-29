package com.dho.LeBordelDeDho.dal;


import com.dho.LeBordelDeDho.bo.Telephone;
import com.dho.LeBordelDeDho.exceptions.BusinessException;

import java.util.List;

public interface TelephoneDAO {
    Telephone read(long idTelephone);
    Telephone readByIdCustomer(long idClient);
    
    List<Telephone> findAll();
    
    void create(Telephone telephone) throws BusinessException;
    void update(Telephone telephone) throws BusinessException;
    void delete(long id_telephone) throws BusinessException;
}
