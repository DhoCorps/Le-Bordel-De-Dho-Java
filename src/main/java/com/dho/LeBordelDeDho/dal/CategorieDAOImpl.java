package com.dho.LeBordelDeDho.dal;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.dho.LeBordelDeDho.bo.Categorie;
import com.dho.LeBordelDeDho.exceptions.BusinessCode;
import com.dho.LeBordelDeDho.exceptions.BusinessException;

@Repository
public class CategorieDAOImpl implements CategorieDAO {

	private static final String FIND_CATEGORIE_BY_ID = "SELECT id_categorie, intitule_categorie, description_categorie, url_photo_categorie FROM categorie WHERE id_categorie = :idCategorie";
	private static final String FIND_CATEGORIE_BY_INTITULE = "SELECT id_categorie, intitule_categorie, description_categorie, url_photo_categorie FROM categorie WHERE intitule_categorie = :intituleCategorie";
	private static final String FIND_ALL_CATEGORIE = "SELECT id_categorie, intitule_categorie, description_categorie, url_photo_categorie  FROM categorie ORDER BY intitule_categorie ASC";
	private static final String CREATE_CATEGORIE = "INSERT INTO categorie(intitule_categorie, description_categorie, url_photo_categorie) VALUES (:intituleCategorie, :descriptionCategorie, :urlPhotoCategorie)";
	private static final String UPDATE_CATEGORIE = "UPDATE categorie SET intitule_categorie = :intituleCategorie, description_categorie = :descriptionCategorie , url_photo_categorie = :urlPhotoCategorie WHERE id_categorie = :idCategorie";
	private static final String DELETE_CATEGORIE = "DELETE FROM categorie WHERE id_categorie = :idCategorie";

	
	
	@Autowired
	private NamedParameterJdbcTemplate jdbcTemplate;
	
	@Override
	public void create(Categorie categorie) throws BusinessException {
		
		if (categorie == null) {
            BusinessException be = new BusinessException();
            be.add(BusinessCode.VALIDATION_CATEGORIE_NULL);
            throw be;
        }
		
		KeyHolder keyHolder = new GeneratedKeyHolder();
		
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		namedParameters.addValue("intituleCategorie", categorie.getIntitule_categorie());
		namedParameters.addValue("descriptionCategorie", categorie.getDescription_categorie());
		namedParameters.addValue("urlPhotoCategorie", categorie.getUrl_photo_categorie());
		
		
		
		jdbcTemplate.update(CREATE_CATEGORIE, namedParameters, keyHolder);
		
		 if (keyHolder.getKey() != null) {
	         categorie.setId_categorie(keyHolder.getKey().longValue());
	     }
	}
	
	@Override
	public void update(Categorie categorie) throws BusinessException {
		
		if (categorie == null) {
            BusinessException be = new BusinessException();
            be.add(BusinessCode.VALIDATION_CATEGORIE_NULL);
            throw be;
        }
		
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		namedParameters.addValue("intituleCategorie", categorie.getIntitule_categorie());
		namedParameters.addValue("descriptionCategorie", categorie.getDescription_categorie());
		namedParameters.addValue("urlPhotoCategorie", categorie.getUrl_photo_categorie());
		
		
		
		jdbcTemplate.update(UPDATE_CATEGORIE, namedParameters);
	}
	
	
	@Override
	public Categorie read(long idCategorie) {
		
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		namedParameters.addValue("idCategorie", idCategorie);
		return jdbcTemplate.queryForObject(FIND_CATEGORIE_BY_ID, namedParameters, new BeanPropertyRowMapper<>(Categorie.class));
	}
	
	
	@Override
	public Categorie read(String intituleCategorie) {
		
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		namedParameters.addValue("intituleCategorie", intituleCategorie);
		return jdbcTemplate.queryForObject(FIND_CATEGORIE_BY_INTITULE, namedParameters, new BeanPropertyRowMapper<>(Categorie.class));
	}
	

	@Override
	public List<Categorie> findAll() {
		
		return jdbcTemplate.query(FIND_ALL_CATEGORIE, new BeanPropertyRowMapper<>(Categorie.class));
		
	}
	
	@Override
	public void delete(long idCategorie) throws BusinessException {
	
		if (idCategorie < 1) {
            BusinessException be = new BusinessException();
            be.add(BusinessCode.VALIDATION_CATEGORIE_NULL);
            throw be;
        }
		
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		namedParameters.addValue("idCategorie", idCategorie);
		jdbcTemplate.update(DELETE_CATEGORIE, namedParameters);
	
	}

}

