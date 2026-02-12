package com.luis.cursospringboot.portfolio.myportfoliobackend.repository;

import com.luis.cursospringboot.portfolio.myportfoliobackend.model.User;

import java.util.Optional;

public interface IUserRepository {
    Optional<User> findByUsername(String username);


}
