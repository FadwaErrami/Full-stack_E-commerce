package app.ensaf.service;

import app.ensaf.model.User;
import app.ensaf.repository.UserRepository;
import app.ensaf.security.JwtUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtUtils jwtUtils;

	public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtils jwtUtils) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtUtils = jwtUtils;
	}

	public String register(User user) {
	    Optional<User> existing = userRepository.findByEmail(user.getEmail());
	    if (existing.isPresent()) {
	        throw new RuntimeException("Email déjà utilisé");
	    }
	    
	    user.setPassword(passwordEncoder.encode(user.getPassword()));
	    user.setRole("ROLE_USER");

	    User savedUser = userRepository.save(user); // sauvegarde
	    System.out.println("✅ User saved: " + savedUser.getId() + ", email: " + savedUser.getEmail());
	    System.out.println("Total users in DB: " + userRepository.count());

	    return jwtUtils.generateToken(user.getEmail());
	}

	public String login(String email, String rawPassword) {
		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Email incorrect"));
		if (!passwordEncoder.matches(rawPassword, user.getPassword())) {
			throw new RuntimeException("Mot de passe incorrect");
		}
		return jwtUtils.generateToken(user.getEmail());
	}
}
