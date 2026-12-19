package com.JobConnect.JobConnect.service;


import com.JobConnect.JobConnect.dto.userDto;
import com.JobConnect.JobConnect.dto.userResponseDto;
import com.JobConnect.JobConnect.entity.User;
import com.JobConnect.JobConnect.mapper.userMapper;
import com.JobConnect.JobConnect.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class userService {

    private final UserRepository userRepository;
    private final userMapper mapper;

    public userResponseDto createUser(userDto userDto)
    {
        User user =mapper.toEntity(userDto);
        User userCreated=userRepository.save(user);
        return mapper.toResponseDto(userCreated);
    }

    public List<userResponseDto> getAllUsers()
    {
        List <User> users=userRepository.findAll();

        return users.stream().map(mapper::toResponseDto).toList();

    }

    public userResponseDto getUserById(Long id)
    {
        User user= userRepository.getById(id);
        return  mapper.toResponseDto(user);
    }



}
