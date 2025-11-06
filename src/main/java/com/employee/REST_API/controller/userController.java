package com.employee.REST_API.controller;

import com.employee.REST_API.dto.userDTO;
import com.employee.REST_API.service.userService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
@CrossOrigin(origins = "*")
public class userController {

    private userService service;

    @PostMapping
    public userDTO createUser(@RequestBody userDTO dto){
        return service.create(dto);
    }

    @GetMapping
    public List<userDTO> getUser(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public userDTO getUserById(@PathVariable Long id){
        return service.getUserById(id);
    }

    @PutMapping("/{id}")
    public userDTO updateUserById(@PathVariable Long id, @RequestBody userDTO dto){
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteUserById(@PathVariable Long id){
        service.delete(id);
        return "User Deleted SuccessFully";
    }

}
