package br.com.empresa.main;

import br.com.empresa.dao.FuncionarioDao;
import br.com.empresa.dao.FuncionarioDaoImpl;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class    TesteDelete {
    public static void main(String[] args) {
        EntityManagerFactory fabrica =
                Persistence.createEntityManagerFactory("empresa");

        EntityManager em = fabrica.createEntityManager();

        FuncionarioDao dao = new FuncionarioDaoImpl(em);

        try {
            dao.remover(3);
            dao.commit();
            System.out.println("Funcionario removido!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
