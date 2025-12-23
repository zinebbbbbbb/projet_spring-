package com.example.service_vente.service;


import com.example.service_vente.Dto.LoginUserDto;
import com.example.service_vente.Dto.RegisterUserDto;
import com.example.service_vente.Repository.UtilisateursRepository;
import com.example.service_vente.models.Utilisateurs;
import jakarta.transaction.Transactional;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {
    private final UtilisateursRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    public AuthenticationService(
            UtilisateursRepository userRepository,
            AuthenticationManager authenticationManager,
            PasswordEncoder passwordEncoder
    ) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public Utilisateurs signup(RegisterUserDto input) {
        Utilisateurs user = new Utilisateurs();
                user.setFullName(input.getFullName());
                user.setEmail(input.getEmail());
                user.setPassword(passwordEncoder.encode(input.getPassword()));

        return userRepository.save(user);
    }

    public Utilisateurs authenticate(LoginUserDto input) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        input.getEmail(),
                        input.getPassword()
                )
        );

        Utilisateurs user = userRepository.findByEmail(input.getEmail());
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }
        return user;


    }
}