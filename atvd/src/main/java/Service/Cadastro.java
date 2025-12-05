package Service;

import Entity.Usuario;

public class Cadastro {

    public Usuario cadastrar(String nome, int idade, String email) {

        if (nome == null || nome.isBlank()) {
            return null;
        }

        if (idade <= 0) {
            return null;
        }

        if (email == null || !email.contains("@") || !email.contains(".com")) {
            return null;
        }

        return new Usuario(nome, idade, email);
    }

}
