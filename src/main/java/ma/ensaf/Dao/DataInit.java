package ma.ensaf.Dao;


import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import ma.ensaf.Model.Role;
import ma.ensaf.Model.User;
import ma.ensaf.Repostory.RoleRepository;
import ma.ensaf.Repostory.UserRepository;
//--- @Configuration----
public class DataInit {

    private final RoleRepository roleRepository;

    DataInit(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Bean
    CommandLineRunner init(RoleRepository roleRepo, UserRepository userRepo, PasswordEncoder encoder) {
        return args -> {

            // ---- Création des rôles ----
            Role roleUser = new Role();
            roleUser.setName("USER");

            Role roleAdmin = new Role();
            roleAdmin.setName("ADMIN");

            Role rolePharmacien = new Role();
            rolePharmacien.setName("PHARMACIEN");

            Role roleCAISSIER = new Role();
            roleCAISSIER.setName("CAISSIER");

            roleRepo.save(roleUser);
            roleRepo.save(roleAdmin);
            roleRepo.save(rolePharmacien);
            roleRepo.save(roleCAISSIER);

            // ---- Création des utilisateurs ----
            User user = new User();
            user.setUsername("user");
            user.setPassword(encoder.encode("user"));
            user.setRoles(Set.of(roleUser));

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(encoder.encode("admin123"));
            admin.setRoles(Set.of(roleAdmin));

            User pharma = new User();
            pharma.setUsername("pharma");
            pharma.setPassword(encoder.encode("pharma123"));
            pharma.setRoles(Set.of(rolePharmacien));

            User caisse = new User();
            caisse.setUsername("caisse");
            caisse.setPassword(encoder.encode("caisse123"));
            caisse.setRoles(Set.of(roleCAISSIER));

            userRepo.save(user);
            userRepo.save(admin);
            userRepo.save(pharma);
            userRepo.save(caisse);
        };
    }

}