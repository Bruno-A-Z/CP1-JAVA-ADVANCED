package br.com.empresa.main;

import br.com.empresa.model.Funcionario;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;


public class TestePesquisa {

    public static void main(String[] args) {
        //Criar a fabrica de entity manager
        EntityManagerFactory fabrica = Persistence.createEntityManagerFactory("empresa");

        //Criar o entity manager
        EntityManager em = fabrica.createEntityManager();

        //Pesquisar um funcionario pelo id
        Funcionario funcionario = em.find(Funcionario.class, 1);

        //Exibir o nome do funcionario
        System.out.println(funcionario.getNome());

        System.out.println("Funcionario pesquisado!");
    }
}
