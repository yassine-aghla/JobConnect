package com.JobConnect.JobConnect.mapper;
import com.JobConnect.JobConnect.dto.userDto;
import com.JobConnect.JobConnect.dto.userResponseDto;
import com.JobConnect.JobConnect.entity.User;
import org.mapstruct.Mapper;
@Mapper(componentModel="spring")
public interface userMapper {

    userDto toDto(User user);

    userResponseDto toResponseDto(User user);

    User toEntity(userDto userDto);


}
