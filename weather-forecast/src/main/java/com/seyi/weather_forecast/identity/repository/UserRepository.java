package com.seyi.weather_forecast.identity.repository;

import com.seyi.weather_forecast.identity.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, UUID> {

    Optional<UserEntity> findByUserName(String email);
    Optional<UserEntity> findByEmailHash(String emailHash);
    Optional<UserEntity> findByEmailHashAndApiKey(String emailHash, String apiKey);
    Optional<UserEntity> findByApiKey(String apiKey);
    boolean existsByEmailHash(String emailHash);

}
