package com.dho.LeBordelDeDho.dal;

import com.dho.LeBordelDeDho.bo.Adresse;
import com.dho.LeBordelDeDho.bo.Telephone;
import com.dho.LeBordelDeDho.exceptions.BusinessCode;
import com.dho.LeBordelDeDho.exceptions.BusinessException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TelephoneDAOImpl implements TelephoneDAO{

    private static final String CREATE_TELEPHONE = "INSERT INTO telephone (number, id_telephone, id_client) VALUES (:number, :id_telephone, :id_client)";
    private static final String UPDATE_TELEPHONE = "UPDATE telephone SET number = :numeroTelephone, id_client = :id_client WHERE id_telephone = :idTelephone";
    private static final String DELETE_TELEPHONE = "DELETE FROM telephone WHERE id_telephone = :id_telephone";
	private static final String FIND_ALL_TELEPHONE = "SELECT (id_telephone, number, id_client FROM telephone";
	private static final String FIND_TELEPHONE_BY_ID_MEMBRE = "SELECT (id_telephone, number, id_client FROM telephone WHERE id_client = :idClient";
	private static final String FIND_TELEPHONE_BY_ID = "SELECT (id_telephone, number, id_client FROM telephone WHERE id_telphone = :idTelephone";
    
	@Autowired
	private NamedParameterJdbcTemplate jdbcTemplate;

    @Override
    public Telephone read(long idTelephone) {
    	
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		namedParameters.addValue("idTelephone", idTelephone);
		return jdbcTemplate.queryForObject(FIND_TELEPHONE_BY_ID, namedParameters, new BeanPropertyRowMapper<>(Telephone.class));
    }

    @Override
    public Telephone readByIdCustomer(long idClient) {
        
    	MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		namedParameters.addValue("idClient", idClient);
		return jdbcTemplate.queryForObject(FIND_TELEPHONE_BY_ID_MEMBRE, namedParameters, new BeanPropertyRowMapper<>(Telephone.class));
    
    	
    }

    @Override
    public List<Telephone> findAll() {
    	
    	return jdbcTemplate.query(FIND_ALL_TELEPHONE, new BeanPropertyRowMapper<>(Telephone.class));
    }

    @Override
    public void create(Telephone telephone) throws BusinessException {

        if (telephone == null) {
            BusinessException be = new BusinessException();
            be.add(BusinessCode.VALIDATION_TELEPHONE_NULL);
            throw be;
        }

        KeyHolder keyHolder = new GeneratedKeyHolder();

    	
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		namedParameters.addValue("idTelephone", telephone.getId_telephone());
		namedParameters.addValue("idMembre", telephone.getId_client());
		namedParameters.addValue("numeroTelephone", telephone.getNumber());
		
		jdbcTemplate.update(CREATE_TELEPHONE, namedParameters, keyHolder);
 	
		 if (keyHolder.getKey() != null) {
	            telephone.setId_telephone(keyHolder.getKey().longValue());
	        }
		
    }

    @Override
    public void update(Telephone telephone) throws BusinessException {
		
    	if (telephone == null) {
            BusinessException be = new BusinessException();
            be.add(BusinessCode.VALIDATION_TELEPHONE_NULL);
            throw be;
        }
    	
    	MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		namedParameters.addValue("idTelephone", telephone.getId_telephone());
		namedParameters.addValue("idMembre", telephone.getId_client());
		namedParameters.addValue("numeroTelephone", telephone.getNumber());
		
		jdbcTemplate.update(UPDATE_TELEPHONE, namedParameters);
 	
    }

    @Override
    public void delete(long idTelephone) throws BusinessException {

    	if (idTelephone < 1) {
            BusinessException be = new BusinessException();
            be.add(BusinessCode.VALIDATION_TELEPHONE_NULL);
            throw be;
        }
    	
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		namedParameters.addValue("idTelephone", idTelephone);
		
		jdbcTemplate.update(DELETE_TELEPHONE, namedParameters);

    }
}
