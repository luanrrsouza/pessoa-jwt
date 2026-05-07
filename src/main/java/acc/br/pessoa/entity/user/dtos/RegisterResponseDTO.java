package acc.br.pessoa.entity.user.dtos;

import acc.br.pessoa.entity.enums.UserRoles;

public record RegisterResponseDTO(Long id, String login, UserRoles role) {
}
