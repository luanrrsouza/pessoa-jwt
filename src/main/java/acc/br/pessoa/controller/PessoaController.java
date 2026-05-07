package acc.br.pessoa.controller;

import java.util.List;
import java.util.Optional;

import acc.br.pessoa.entity.Pessoa;
import acc.br.pessoa.service.PessoaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/pessoas")
@Tag(name = "Pessoas", description = "Endpoints para gerenciamento de pessoas")
@SecurityRequirement(name = "bearer-key")
public class PessoaController {

    @Autowired
    private PessoaService service;

    @GetMapping
    @Operation(summary = "Listar pessoas", description = "Retorna todas as pessoas cadastradas")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pessoas retornadas com sucesso"),
            @ApiResponse(responseCode = "401", description = "Token ausente ou invalido"),
            @ApiResponse(responseCode = "403", description = "Acesso negado")
    })
    public List<Pessoa> getAllPessoas() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar pessoa por ID", description = "Retorna uma pessoa pelo ID informado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pessoa encontrada"),
            @ApiResponse(responseCode = "401", description = "Token ausente ou invalido"),
            @ApiResponse(responseCode = "403", description = "Acesso negado"),
            @ApiResponse(responseCode = "404", description = "Pessoa nao encontrada")
    })
    public ResponseEntity<Pessoa> getPessoaById(@Parameter(description = "ID da pessoa") @PathVariable Long id) {
        Optional<Pessoa> p = service.getPessoaById(id);
        return p.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Criar pessoa", description = "Cadastra uma nova pessoa")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pessoa criada com sucesso"),
            @ApiResponse(responseCode = "401", description = "Token ausente ou invalido"),
            @ApiResponse(responseCode = "403", description = "Acesso negado")
    })
    public Pessoa createPessoa(@RequestBody Pessoa pessoa) {
        return service.save(pessoa);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar pessoa", description = "Atualiza os dados de uma pessoa existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pessoa atualizada com sucesso"),
            @ApiResponse(responseCode = "401", description = "Token ausente ou invalido"),
            @ApiResponse(responseCode = "403", description = "Acesso negado"),
            @ApiResponse(responseCode = "404", description = "Pessoa nao encontrada")
    })
    public ResponseEntity<Pessoa> updateContato(@Parameter(description = "ID da pessoa") @PathVariable Long id,
                                                @RequestBody Pessoa pessoaDetails) {
        Optional<Pessoa> updatePessoa = service.update(id, pessoaDetails);
        return updatePessoa.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir pessoa", description = "Remove uma pessoa pelo ID informado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Pessoa excluida com sucesso"),
            @ApiResponse(responseCode = "401", description = "Token ausente ou invalido"),
            @ApiResponse(responseCode = "403", description = "Acesso negado")
    })
    public ResponseEntity<Void> delete(@Parameter(description = "ID da pessoa") @PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
