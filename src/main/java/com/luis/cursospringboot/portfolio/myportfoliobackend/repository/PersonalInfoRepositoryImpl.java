package com.luis.cursospringboot.portfolio.myportfoliobackend.repository;

import com.luis.cursospringboot.portfolio.myportfoliobackend.model.PersonalInfo;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import lombok.RequiredArgsConstructor;

import java.sql.PreparedStatement;
import java.sql.Types;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

//Spring le dice que esta clase es un repository y su trabajo principal es hablar con la DB
//Si ocurre un error este devuelve un error que permite
@Repository
@RequiredArgsConstructor
public class PersonalInfoRepositoryImpl implements IPersonalInfoRepository{

    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<PersonalInfo> personalInfoRowMapper = (rs, nm) -> {
        PersonalInfo info = new PersonalInfo();
        info.setId(rs.getLong("id"));
        info.setFirstName(rs.getString("first_name"));
        info.setLastName(rs.getString("last_name"));
        info.setTitle(rs.getString("title"));
        info.setProfileDescription(rs.getString("profile_description"));
        info.setProfileImageUrl(rs.getString("profile_image_url"));
        //Usar el getObject para los datos que sean nulos
        info.setYearsOfExperience(rs.getObject("years_of_experience", Integer.class)); // Usar getObject para nulos
        info.setEmail(rs.getString("email"));
        info.setPhone(rs.getString("phone"));
        info.setLinkedinUrl(rs.getString("linkedin_url"));
        info.setGithubUrl(rs.getString("github_url"));
        return info;
    };

    @Override
    public PersonalInfo save(PersonalInfo personalInfo) {

        String sql = ( personalInfo.getId() == null )
                ? "INSERT INTO personal_info (first_name, last_name, title, profile_description, profile_image_url, years_of_experience, email, phone, linkedin_url, github_url) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
                : "UPDATE personal_info SET first_name=?, last_name=?, title=?, profile_description=?, profile_image_url=?, years_of_experience=?, email=?, phone=?, linkedin_url=?, github_url=? WHERE id=?";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        if( personalInfo.getId() == null ){
            jdbcTemplate.update( sql,
                    personalInfo.getFirstName(),
                    personalInfo.getLastName(),
                    personalInfo.getTitle(),
                    personalInfo.getProfileDescription(),
                    personalInfo.getProfileImageUrl(),
                    personalInfo.getYearsOfExperience(),
                    personalInfo.getEmail(),
                    personalInfo.getPhone(),
                    personalInfo.getLinkedinUrl(),
                    personalInfo.getGithubUrl()
            );
            //Una vez que lo creemos queremos recuperarlo
            jdbcTemplate.update( con -> {
                PreparedStatement ps = con.prepareStatement( sql, new String []{"id"});
                ps.setString( 1, personalInfo.getFirstName() );
                ps.setString( 2, personalInfo.getLastName());
                ps.setString( 3, personalInfo.getTitle());
                ps.setString( 4, personalInfo.getProfileDescription());
                ps.setString( 5, personalInfo.getProfileImageUrl());
                //! Para tipos primitivos que pueden ser nulos en DB (INT), usa setNull si el valor es nulo
                if (personalInfo.getYearsOfExperience() == null) {
                    ps.setNull(6, Types.INTEGER);
                } else {
                    ps.setInt(6, personalInfo.getYearsOfExperience());
                }
                ps.setString( 7, personalInfo.getEmail() );
                ps.setString( 8, personalInfo.getPhone());
                ps.setString( 9, personalInfo.getLinkedinUrl());
                ps.setString( 10, personalInfo.getGithubUrl());
                return ps;
            }, keyHolder);

            personalInfo.setId( Objects.requireNonNull(keyHolder.getKey()).longValue());

            return personalInfo;
        }

        jdbcTemplate.update( sql,
                personalInfo.getFirstName(),
                personalInfo.getLastName(),
                personalInfo.getTitle(),
                personalInfo.getProfileDescription(),
                personalInfo.getProfileImageUrl(),
                personalInfo.getYearsOfExperience(),
                personalInfo.getEmail(),
                personalInfo.getPhone(),
                personalInfo.getLinkedinUrl(),
                personalInfo.getGithubUrl(),
                personalInfo.getId()
        );

        return personalInfo;
    }

    //! Estamos ocultando por si en dado caso tenemos un ID repetido
//    @Override
//    public Optional<PersonalInfo> findById(Long id) {
//        String sql = "SELECT * FROM personal_info WHERE id = ?";
//        List<PersonalInfo> infos = jdbcTemplate( sql, personalInfoRowMapper );
//        return infos.stream().findFirst();
//    }

    @Override
    public Optional<PersonalInfo> findById(Long id) {
        String sql = "SELECT * FROM personal_info WHERE id = ?";
        try{
            //!Esto retorna solo el primero
            return Optional.ofNullable( jdbcTemplate.queryForObject( sql, personalInfoRowMapper, id ));
        } catch ( EmptyResultDataAccessException e ){
            return Optional.empty();
        }
    }

    @Override
    public List<PersonalInfo> findAll() {
        String sql = "SELECT * FROM personal_info";
        return jdbcTemplate.query( sql, personalInfoRowMapper);
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM personal_info WHERE id = ?";
        jdbcTemplate.update( sql, id );
    }
}
