package app.ensaf.controller;

import app.ensaf.model.User;
import app.ensaf.repository.UserRepository;
import app.ensaf.security.JwtUtils;
import com.google.api.client.googleapis.auth.oauth2.*;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.client.http.javanet.NetHttpTransport;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class GoogleAuthController {

    @Value("${google.client.id}")
    private String googleClientId;

    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;

    public GoogleAuthController(UserRepository userRepository, JwtUtils jwtUtils) {
        this.userRepository = userRepository;
        this.jwtUtils = jwtUtils;
    }

    @PostMapping("/google")
    public ResponseEntity<?> loginWithGoogle(@RequestBody Map<String, String> request) throws Exception {

        String idTokenString = request.get("token");

        GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(new NetHttpTransport(), new GsonFactory())
                .setAudience(Collections.singletonList(googleClientId))
                .build();

        GoogleIdToken idToken = verifier.verify(idTokenString);

        if (idToken == null) {
            return ResponseEntity.status(401).body("Invalid Google Token");
        }

        GoogleIdToken.Payload payload = idToken.getPayload();

        String email = payload.getEmail();
        String name = (String) payload.get("name");

        // 1) Vérifier si l’utilisateur existe dans MongoDB
        
       
        User user = userRepository.findByEmail(email)
        	    .orElseGet(() -> {
        	        User newUser = new User();
        	        newUser.setEmail(email);
        	        newUser.setUsername(name);
        	        newUser.setPassword(null);
        	        newUser.setRole("USER");
        	        return userRepository.save(newUser);
        	    });

        if (user == null) {
            // 2) Créer un nouveau compte
            user = new User();
            user.setEmail(email);
            user.setUsername(name);
            user.setPassword(null); // inutile pour Google login
            user.setRole("USER");
            userRepository.save(user);
        }

        // 3) Générer ton JWT interne
        String jwt = jwtUtils.generateToken(email);

        return ResponseEntity.ok(Map.of(
                "token", jwt,
                "email", email,
                "username", name
        ));
    }
}
