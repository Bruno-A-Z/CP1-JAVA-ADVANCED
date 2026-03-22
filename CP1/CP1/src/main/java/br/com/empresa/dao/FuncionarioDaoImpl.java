package br.com.empresa.dao;

import javax.persistence.EntityManager;

import br.com.empresa.model.Funcionario;

public class FuncionarioDaoImpl implements FuncionarioDao {

    private EntityManager em;

    public FuncionarioDaoImpl(EntityManager em) {
        this.em = em;
    }

    public void cadastrar(Funcionario funcionario) {
        em.persist(funcionario);
    }

    public void atualizar(Funcionario funcionario) throws Exception {
        buscarPorId(funcionario.getId());
        em.merge(funcionario);
    }

    public void remover(int id) throws Exception {
        Funcionario funcionario = buscarPorId(id);
        em.remove(funcionario);
    }

    public Funcionario buscarPorId(int id) throws Exception {
        Funcionario funcionario = em.find(Funcionario.class, id);
        if (funcionario == null)
            throw new Exception("Funcionario nao encontrado");
        return funcionario;
    }

    public void commit() throws Exception {
        try {
            em.getTransaction().begin();
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception("Erro ao fazer commit");
        }
    }

}