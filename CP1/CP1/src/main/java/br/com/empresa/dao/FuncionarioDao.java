package br.com.empresa.dao;

import br.com.empresa.model.Funcionario;

public interface FuncionarioDao {

    void cadastrar(Funcionario funcionario);

    void atualizar(Funcionario funcionario) throws Exception;

    void remover(int id) throws Exception;

    Funcionario buscarPorId(int id) throws Exception;

    void commit() throws Exception;

}