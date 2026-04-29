package com.dho.LeBordelDeDho.dal;

import com.dho.LeBordelDeDho.bo.Marque;
import com.dho.LeBordelDeDho.exceptions.BusinessCode;
import com.dho.LeBordelDeDho.exceptions.BusinessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MarqueDAOImpl implements MarqueDAO {

    private static final String FIND_MARQUE_BY_ID = """
            SELECT id_marque,
                   intitule_marque AS nom_marque,
                   description_marque,
                   url_photo_marque AS url_logo_marque
            FROM marque
            WHERE id_marque = :idMarque
            """;

    private static final String FIND_MARQUE_BY_INTITULE = """
            SELECT id_marque,
                   intitule_marque AS nom_marque,
                   description_marque,
                   url_photo_marque AS url_logo_marque
            FROM marque
            WHERE intitule_marque = :intituleMarque
            """;

    private static final String FIND_ALL_MARQUE = """
            SELECT id_marque,
                   intitule_marque AS nom_marque,
                   description_marque,
                   url_photo_marque AS url_logo_marque
            FROM marque
            ORDER BY intitule_marque ASC
            """;

    private static final String CREATE_MARQUE = """
            INSERT INTO marque (intitule_marque, description_marque, url_photo_marque)
            VALUES (:nomMarque, :descriptionMarque, :urlLogoMarque)
            """;

    private static final String UPDATE_MARQUE = """
            UPDATE marque
            SET intitule_marque = :nomMarque,
                description_marque = :descriptionMarque,
                url_photo_marque = :urlLogoMarque
            WHERE id_marque = :idMarque
            """;

    private static final String DELETE_MARQUE = """
            DELETE FROM marque
            WHERE id_marque = :idMarque
            """;

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public MarqueDAOImpl(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Marque read(long idMarque) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("idMarque", idMarque);

        try {
            return jdbcTemplate.queryForObject(
                    FIND_MARQUE_BY_ID,
                    params,
                    new BeanPropertyRowMapper<>(Marque.class)
            );
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public Marque read(String intituleMarque) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("intituleMarque", intituleMarque);

        try {
            return jdbcTemplate.queryForObject(
                    FIND_MARQUE_BY_INTITULE,
                    params,
                    new BeanPropertyRowMapper<>(Marque.class)
            );
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public List<Marque> findAll() {
        return jdbcTemplate.query(
                FIND_ALL_MARQUE,
                new BeanPropertyRowMapper<>(Marque.class)
        );
    }

    @Override
    public void create(Marque marque) throws BusinessException {
        if (marque == null) {
            BusinessException be = new BusinessException();
            be.add(BusinessCode.VALIDATION_MARQUE_NULL);
            throw be;
        }

        KeyHolder keyHolder = new GeneratedKeyHolder();
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("nomMarque", marque.getNom_marque())
                .addValue("descriptionMarque", marque.getDescription_marque())
                .addValue("urlLogoMarque", marque.getUrl_logo_marque());

        jdbcTemplate.update(CREATE_MARQUE, params, keyHolder);

        if (keyHolder.getKey() != null) {
            marque.setId_marque(keyHolder.getKey().longValue());
        }
    }

    @Override
    public void update(Marque marque) throws BusinessException {
        if (marque == null) {
            BusinessException be = new BusinessException();
            be.add(BusinessCode.VALIDATION_MARQUE_NULL);
            throw be;
        }

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("idMarque", marque.getId_marque())
                .addValue("nomMarque", marque.getNom_marque())
                .addValue("descriptionMarque", marque.getDescription_marque())
                .addValue("urlLogoMarque", marque.getUrl_logo_marque());

        jdbcTemplate.update(UPDATE_MARQUE, params);
    }

    @Override
    public void delete(long idMarque) throws BusinessException {
        
        if (idMarque < 1) {
            BusinessException be = new BusinessException();
            be.add(BusinessCode.VALIDATION_MARQUE_NULL);
            throw be;
        }
    	
    	MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("idMarque", idMarque);
        jdbcTemplate.update(DELETE_MARQUE, params);
    }

}
