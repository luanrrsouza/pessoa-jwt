package acc.br.pessoa.service;

import acc.br.pessoa.config.security.TokenService;
import acc.br.pessoa.entity.User;
import acc.br.pessoa.entity.user.dtos.AuthenticationDTO;
import acc.br.pessoa.entity.user.dtos.LoginResponseDTO;
import acc.br.pessoa.entity.user.dtos.RegisterDTO;
import acc.br.pessoa.entity.user.dtos.RegisterResponseDTO;
import acc.br.pessoa.repository.UserRepository;
import acc.br.pessoa.service.exception.BadRequestException;
import acc.br.pessoa.service.exception.DuplicateLoginException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public LoginResponseDTO login(AuthenticationDTO data) {
        validateAuthenticationData(data);

        var usernamePassword = new UsernamePasswordAuthenticationToken(data.login(), data.password());
        var auth = this.authenticationManager.authenticate(usernamePassword);
        var token = tokenService.generateToken((User) auth.getPrincipal());

        return new LoginResponseDTO(token);
    }

    @Transactional
    public RegisterResponseDTO register(RegisterDTO data) {
        validateRegisterData(data);

        if (userRepository.existsByLogin(data.login())) {
            throw new DuplicateLoginException(data.login());
        }

        String encryptedPassword = passwordEncoder.encode(data.password());
        User newUser = new User(data.login(), encryptedPassword, data.role());
        User savedUser = userRepository.save(newUser);

        return new RegisterResponseDTO(savedUser.getId(), savedUser.getLogin(), savedUser.getRole());
    }

    private void validateAuthenticationData(AuthenticationDTO data) {
        if (data == null || isBlank(data.login()) || isBlank(data.password())) {
            throw new BadRequestException("Login e senha sao obrigatorios");
        }
    }

    private void validateRegisterData(RegisterDTO data) {
        if (data == null || isBlank(data.login()) || isBlank(data.password()) || data.role() == null) {
            throw new BadRequestException("Login, senha e perfil sao obrigatorios");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
