package org.serverest.test;

import org.apache.hc.core5.http.HttpStatus;
import org.junit.Before;
import org.junit.Test;
import org.serverest.controller.Usuario;
import org.serverest.factory.UsuarioFactory;
import org.serverest.model.UsuarioDTO;
import org.serverest.util.Ambiente;
import org.serverest.util.Mensagem;

public class TestExercicio01 {
    private String ambiente;
    private String adminUser = "true";

    @Before
    public void definirAmbiente() {
        ambiente = Ambiente.localhost;
    }

    @Test
    public void validarExercicio01() {
        //A - Listar usuarios
        Usuario.listar(HttpStatus.SC_OK, ambiente);

        //B - Cadastrar usuario
        UsuarioDTO admin = UsuarioFactory.criar(adminUser);
        Usuario.cadastrar(admin, HttpStatus.SC_CREATED, Mensagem.cadastroSucesso, ambiente);

        //C - Listar detalhes do usuario
        Usuario.buscarPorId(admin, HttpStatus.SC_OK, ambiente);

        //D - Excluir usuario
        Usuario.excluir(admin, HttpStatus.SC_OK, Mensagem.exclusaoSucesso, ambiente);
    }
}
