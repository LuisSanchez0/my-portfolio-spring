package com.luis.cursospringboot.portfolio.myportfoliobackend.repository;

import com.luis.cursospringboot.portfolio.myportfoliobackend.model.PersonalInfo;
import com.luis.cursospringboot.portfolio.myportfoliobackend.model.Skill;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Types;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class SkillRepositoryImpl implements ISkillRepository{

    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Skill> skillRowMapper = (rs, nm) -> {
        Skill skill = new Skill();
        skill.setId( rs.getLong("id"));
        skill.setName(rs.getString("name"));
        skill.setIconClass( rs.getString("icon_class"));
        skill.setLevelPercentage(rs.getInt("level_percentage"));
        skill.setPersonalInfoId( rs.getLong("personal_info_id"));
        return skill;
    };

    @Override
    public Skill save(Skill skill) {
        String sql = ( skill.getId() == null )
                ? "INSERT INTO skills (name, level_percentage, icon_class, personal_info_id) VALUES (?, ?, ?, ?)"
                : "UPDATE skills SET name=?, level_percentage=?, icon_class=?, personal_info_id=? WHERE id=?";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        if( skill.getId() == null ){
            jdbcTemplate.update( sql,
                    skill.getName(),
                    skill.getLevelPercentage(),
                    skill.getIconClass(),
                    skill.getPersonalInfoId()
            );
            //Una vez que lo creemos queremos recuperarlo
            jdbcTemplate.update( con -> {
                PreparedStatement ps = con.prepareStatement( sql, new String []{"id"});
                ps.setString( 1, skill.getName() );
                ps.setInt( 2, skill.getLevelPercentage());
                ps.setString( 3, skill.getIconClass());
                ps.setLong( 4, skill.getPersonalInfoId());
                //! Para tipos primitivos que pueden ser nulos en DB (INT), usa setNull si el valor es nulo
                return ps;
            }, keyHolder);

            skill.setId( Objects.requireNonNull(keyHolder.getKey()).longValue());

            return skill;
        }

        jdbcTemplate.update( sql,
                skill.getName(),
                skill.getLevelPercentage(),
                skill.getIconClass(),
                skill.getPersonalInfoId(),
                skill.getId()
        );

        return skill;
    }

    @Override
    public Optional<Skill> findById(Long id) {
        String sql = "SELECT * FROM skills WHERE id = ?";
        try{
            //!Esto retorna solo el primero
            return Optional.ofNullable( jdbcTemplate.queryForObject( sql, skillRowMapper, id ));
        } catch ( EmptyResultDataAccessException e ){
            return Optional.empty();
        }
    }

    @Override
    public List<Skill> findAll() {
        String sql = "SELECT * FROM skills";
        return jdbcTemplate.query( sql, skillRowMapper);
    }

    @Override
    public List<Skill> findByPersonalInfoId(Long personalInfoId) {
        String sql = "SELECT * FROM skills WHERE personal_info_id = ?";
        return jdbcTemplate.query( sql, skillRowMapper, personalInfoId);
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM skills WHERE id = ?";
        jdbcTemplate.update( sql, id );
    }
}
