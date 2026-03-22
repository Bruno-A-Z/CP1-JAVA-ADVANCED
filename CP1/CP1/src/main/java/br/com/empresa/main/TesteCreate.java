package br.com.empresa.main;

import br.com.empresa.dao.FuncionarioDao;
import br.com.empresa.dao.FuncionarioDaoImpl;
import br.com.empresa.model.Funcionario;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class TesteCreate extends TesteDao {
    public static void main(String[] args) {
        EntityManagerFactory fabrica =
                Persistence.createEntityManagerFactory("empresa");

        EntityManager em = fabrica.createEntityManager();

        FuncionarioDao dao = new FuncionarioDaoImpl(em);

        Funcionario func = new Funcionario(
                "Marcio",
                18,
                "Dev",
                160,

                50,
                0
        );

        try {
            dao.cadastrar(func);
            dao.commit();
            System.out.println("Funcionario cadastrado!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
