package br.com.empresa.main;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import br.com.empresa.dao.FuncionarioDao;
import br.com.empresa.dao.FuncionarioDaoImpl;
import br.com.empresa.model.Funcionario;

public class TesteDao {

    public static void main(String[] args) {
        //Criar a fábrica
        EntityManagerFactory fabrica =
                Persistence.createEntityManagerFactory("empresa");

        //Criar o EntityManager
        EntityManager em = fabrica.createEntityManager();

        //Instanciar o DAO
        FuncionarioDao dao = new FuncionarioDaoImpl(em);

        //CREATE (INSERT)
        Funcionario func = new Funcionario(
                "Julinha",
                19,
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

        //READ (SELECT)
        try {
            Funcionario busca = dao.buscarPorId(2);
            System.out.println(busca.getNome());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //UPDATE
        try {
            func.setNome("Julia");
            dao.atualizar(func);
            dao.commit();
            System.out.println("Funcionario atualizado!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //DELETE
        try {
            dao.remover(2);
            dao.commit();
            System.out.println("Funcionario removido!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}