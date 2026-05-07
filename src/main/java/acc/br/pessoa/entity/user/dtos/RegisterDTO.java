package acc.br.pessoa.entity.user.dtos;

import acc.br.pessoa.entity.enums.UserRoles;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegisterDTO(
        @NotBlank String login,
        @NotBlank String password,
        @NotNull UserRoles role
) {
}
