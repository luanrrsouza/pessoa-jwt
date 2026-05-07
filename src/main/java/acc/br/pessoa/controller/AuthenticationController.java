package acc.br.pessoa.controller;

import acc.br.pessoa.entity.user.dtos.AuthenticationDTO;
import acc.br.pessoa.entity.user.dtos.LoginResponseDTO;
import acc.br.pessoa.entity.user.dtos.RegisterDTO;
import acc.br.pessoa.entity.user.dtos.RegisterResponseDTO;
import acc.br.pessoa.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
@Tag(name = "Autenticacao", description = "Endpoints para autenticacao de usuarios")
public class AuthenticationController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "Login", description = "Autentica o usuario e retorna um token JWT")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Login realizado com sucesso"),
            @ApiResponse(responseCode = "401", description = "Credenciais invalidas")
    })
    public ResponseEntity<LoginResponseDTO> login(@RequestBody AuthenticationDTO data) {
        return ResponseEntity.ok(authService.login(data));
    }

    @PostMapping("/register")
    @Operation(summary = "Cadastrar usuario", description = "Cadastra um novo usuario para autenticacao")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario cadastrado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Login ja cadastrado")
    })
    public ResponseEntity<RegisterResponseDTO> register(@RequestBody RegisterDTO data) {
        return ResponseEntity.ok(authService.register(data));
    }
}
