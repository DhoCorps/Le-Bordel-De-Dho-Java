package com.dho.LeBordelDeDho.dal;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.dho.LeBordelDeDho.bo.Adresse;
import com.dho.LeBordelDeDho.exceptions.BusinessCode;
import com.dho.LeBordelDeDho.exceptions.BusinessException;

@Repository
public class AdresseDAOImpl implements AdresseDAO {

	private static final String FIND_ADRESS_BY_ID = "SELECT id_adresse, numero_rue; nom-rue, code_postal, ville FROM adresse WHERE id_adresse = :idAdresse";
	private static final String FIND_ADRESS_BY_ID_MEMBER = "SELECT id_adresse, numero_rue; nom-rue, code_postal, ville   FROM adress WHERE id_client_adresse = :idClient";
	private static final String FIND_ALL_ADRESS = "SELECT id_adresse, numero_rue; nom-rue, code_postal, ville  FROM adresse";
	private static final String CREATE_ADRESS = "INSERT INTO adresse(id_client,id_adresse, numero_rue; nom_rue, code_postal, ville) VALUES (:idClient, :numeroRue, :nomRue, :codePostal,:ville,:pays)";
	private static final String UPDATE_ADRESS = "UPDATE adresse SET numero_rue = :numeroRue, nom_rue = :nomRue, code_postal = :codePostal, ville = :ville, pays = :pays WHERE id_adresse = :idAdresse";
	private static final String DELETE_ADRESS = "DELETE FROM adresse WHERE id_adresse = :idAdresse";

	
	
	@Autowired
	private NamedParameterJdbcTemplate jdbcTemplate;
	
	@Override
	public void create(Adresse adresse) throws BusinessException {
		
		if (adresse == null) {
            BusinessException be = new BusinessException();
            be.add(BusinessCode.VALIDATION_ADRESSE_NULL);
            throw be;
        }
		
		KeyHolder keyHolder = new GeneratedKeyHolder();
		
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		
		namedParameters.addValue("idClient", adresse.getId_client());
		namedParameters.addValue("numeroRue", adresse.getNumero_rue());
		namedParameters.addValue("nomRue", adresse.getNom_rue());
		namedParameters.addValue("codePostal", adresse.getCode_postal());
		namedParameters.addValue("ville", adresse.getVille());
		namedParameters.addValue("pays", adresse.getPays());
		
		
		jdbcTemplate.update(CREATE_ADRESS, namedParameters, keyHolder);
		
		 if (keyHolder.getKey() != null) {
	            adresse.setId_adresse(keyHolder.getKey().longValue());
	     }
		
	}
	
	@Override
	public void update(Adresse adresse) throws BusinessException {
		
		if (adresse == null) {
            BusinessException be = new BusinessException();
            be.add(BusinessCode.VALIDATION_ADRESSE_NULL);
            throw be;
        }
		
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		
		namedParameters.addValue("numeroRue", adresse.getNumero_rue());
		namedParameters.addValue("nomRue", adresse.getNom_rue());
		namedParameters.addValue("codePostal", adresse.getCode_postal());
		namedParameters.addValue("ville", adresse.getVille());
		namedParameters.addValue("pays", adresse.getPays());
		
		jdbcTemplate.update(UPDATE_ADRESS, namedParameters);
	}
	
	
	@Override
	public Adresse read(long idAdresse) {
		
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		namedParameters.addValue("idAdresse", idAdresse);
		return jdbcTemplate.queryForObject(FIND_ADRESS_BY_ID, namedParameters, new BeanPropertyRowMapper<>(Adresse.class));
	}
	
	
	@Override
	public Adresse readByCustomer(long idClient) {
		
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		namedParameters.addValue("idClient", idClient);
		return jdbcTemplate.queryForObject(FIND_ADRESS_BY_ID_MEMBER, namedParameters, new BeanPropertyRowMapper<>(Adresse.class));
	}
	

	@Override
	public List<Adresse> findAll() {
		
		return jdbcTemplate.query(FIND_ALL_ADRESS, new BeanPropertyRowMapper<>(Adresse.class));
		
	}
	
	@Override
	public void delete(long idAdresse) throws BusinessException {
		
		if (idAdresse < 1) {
            BusinessException be = new BusinessException();
            be.add(BusinessCode.VALIDATION_ADRESSE_NULL);
            throw be;
        }
		
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		namedParameters.addValue("idAdresse", idAdresse);
		jdbcTemplate.update(DELETE_ADRESS, namedParameters);
	
	}

}