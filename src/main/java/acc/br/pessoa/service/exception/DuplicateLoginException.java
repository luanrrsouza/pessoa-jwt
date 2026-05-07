package acc.br.pessoa.service.exception;

public class DuplicateLoginException extends BadRequestException {

    public DuplicateLoginException(String login) {
        super("Login ja cadastrado: " + login);
    }
}
