package com.example.filmgestion;

import com.example.filmgestion.model.ERole;
import com.example.filmgestion.model.Role;
import com.example.filmgestion.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {
        if (roleRepository.findByName(ERole.ROLE_CLIENT).isEmpty()) {
            roleRepository.save(new Role(null, ERole.ROLE_CLIENT));
        }
        if (roleRepository.findByName(ERole.ROLE_ADMIN).isEmpty()) {
            roleRepository.save(new Role(null, ERole.ROLE_ADMIN));
        }
    }
}
