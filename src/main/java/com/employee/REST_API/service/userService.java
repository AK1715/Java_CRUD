package com.employee.REST_API.service;

import com.employee.REST_API.dto.userDTO;
import com.employee.REST_API.entity.userEntity;
import com.employee.REST_API.repository.userRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class userService {

    private userRepository users;

//    DTO to Entity
    private userDTO toDTO(userEntity user){
        return new userDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPassword()
        );
    }

//    Entity to DTO
    private userEntity toEntity(userDTO dto){
        userEntity user = new userEntity();
        user.setId(dto.getId());
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());

        return user;
    }

    public userDTO create(userDTO dto){
        userEntity user = toEntity(dto);
        userEntity saved = users.save(user);
        return toDTO(saved);
    }

    public List<userDTO> getAll(){
        return users.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public userDTO getUserById(Long id){
        return users.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("User Not Found"));
    }

    public userDTO update(Long id, userDTO dto){
        return users.findById(id)
                .map(user -> {
                    user.setName(dto.getName());
                    user.setEmail(dto.getEmail());
                    user.setPassword(dto.getPassword());

                    return toDTO(users.save(user));
                }).orElseThrow(() -> new RuntimeException("User Not found"));
    }

    public void delete(Long id){
        users.deleteById(id);
    }



}
