package com.seyi.weather_forecast.identity.entity;

import com.seyi.weather_forecast.common.entity.BaseUUIDEntity;
import com.seyi.weather_forecast.identity.model.UserStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class UserEntity extends BaseUUIDEntity {
    @Column(name = "user_name", nullable = false)
    private String userName;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "email_hash", nullable = false)
    private String emailHash;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "role", nullable = false)
    private String role = "USER";

    @Column(name = "api_key", nullable = false, unique = true)
    private String apiKey;

    @Column(name = "webhook_url")
    private String webhookUrl;

    @Column(name = "user_status", nullable = false)
    private String status = UserStatus.ACTIVE.getValue();
}
