package br.com.nfseflip.modules.auth.api;

import br.com.nfseflip.modules.user.entity.UserEntity;
import br.com.nfseflip.modules.user.repository.UserRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class BootstrapController {

    private final UserRepository users;
    private final PasswordEncoder encoder;

    public BootstrapController(
            UserRepository users,
            PasswordEncoder encoder
    ) {
        this.users = users;
        this.encoder = encoder;
    }

    public record BootstrapRequest(
            @Email
            @NotBlank
            String email,

            @NotBlank
            @Size(min = 12, max = 100)
            String password
    ) {
    }

    @PostMapping("/bootstrap")
    public ResponseEntity<?> bootstrap(
            @RequestBody @Valid BootstrapRequest request
    ) {
        if (users.count() > 0) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of(
                            "error",
                            "O cadastro inicial já foi realizado."
                    ));
        }

        String email = request.email().trim();

        if (users.findByEmailIgnoreCase(email).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "E-mail já cadastrado."));
        }

        UserEntity user = new UserEntity(
                email,
                encoder.encode(request.password())
        );

        users.save(user);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of(
                        "message",
                        "Usuário inicial criado com sucesso.",
                        "email",
                        user.getEmail()
                ));
    }
}
