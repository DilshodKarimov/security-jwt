package com.flamexander.spring.security_jwt.service;


import com.flamexander.spring.security_jwt.entities.Role;
import com.flamexander.spring.security_jwt.repositories.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;

    public Role getUserRole(){
        return roleRepository.findByName("ROLE_USER").get();
    }

}
