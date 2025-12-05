package Teste;

import Service.Cadastro;
import Entity.Usuario;
import org.junit.Assert;
import org.junit.Test;

public class CadastrarTeste {

    @Test
    public void testCadastro() {
        String nome = "Matheus";
        int idade = 23;
        String email = "matheus@gmail.com";

        Cadastro cadastro = new Cadastro();
        Usuario usuario = cadastro.cadastrar(nome, idade, email);

        Assert.assertEquals(nome, usuario.getNome());
        Assert.assertEquals(idade, usuario.getIdade());
        Assert.assertEquals(email, usuario.getEmail());
    }
}
