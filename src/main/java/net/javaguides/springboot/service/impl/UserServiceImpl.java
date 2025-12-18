package net.javaguides.springboot.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import net.javaguides.springboot.dto.UserDto;
import net.javaguides.springboot.entity.User;
import net.javaguides.springboot.mapper.UserMapper;
import net.javaguides.springboot.repository.UserRepository;
import net.javaguides.springboot.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private @Autowired UserRepository userRepository;

    @Override
    public UserDto createUser(UserDto userDto) {
    	
    	//conver DTO to entity
    	
		User newUser = UserMapper.mapDtoToUser(userDto);
         
         User savedUser = userRepository.save(newUser);
         
         //convert entity to DTO
         
         UserDto userResponse = UserMapper.mapUserToDto(savedUser);
         
         return userResponse;
    }

    @Override
    public UserDto getUserById(Long userId) {
        Optional<User> optionalUser = userRepository.findById(userId);
        User user = optionalUser.get();
        return  UserMapper.mapUserToDto(user);
    }

    @Override
    public List<UserDto> getAllUsers() {
       List<User> users =  userRepository.findAll();
       //List<UserDto> userDtos = users.stream().map(user -> UserMapper.mapUserToDto(user)).toList(); /OR Below
       List<UserDto> userDtos = users.stream().map(UserMapper::mapUserToDto).collect(Collectors.toList());
       return userDtos;
    }

    @Override
    public UserDto updateUser(UserDto user) {
        User existingUser = userRepository.findById(user.getId()).get();
        existingUser.setFirstName(user.getFirstName());
        existingUser.setLastName(user.getLastName());
        existingUser.setEmail(user.getEmail());
        User updatedUser = userRepository.save(existingUser);
        return UserMapper.mapUserToDto(updatedUser);
    }

    @Override
    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }
}
