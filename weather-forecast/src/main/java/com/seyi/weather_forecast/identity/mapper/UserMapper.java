package com.seyi.weather_forecast.identity.mapper;

import com.seyi.weather_forecast.identity.dto.CreateUserRequest;
import com.seyi.weather_forecast.identity.dto.LoginUserRequest;
import com.seyi.weather_forecast.identity.dto.UserDto;
import com.seyi.weather_forecast.identity.entity.UserEntity;
import com.seyi.weather_forecast.identity.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedSourcePolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        componentModel = "spring")

public interface UserMapper {
    User fromUserEntity(UserEntity userEntity);

    User fromUserRequest(CreateUserRequest createUserRequest);

    UserEntity toUserEntity(User user);

    UserDto toResponse(User user);
}
