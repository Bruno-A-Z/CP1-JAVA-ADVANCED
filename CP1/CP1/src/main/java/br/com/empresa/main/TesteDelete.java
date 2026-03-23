package br.com.empresa.main;

import br.com.empresa.model.Funcionario;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class TesteDelete {

    //Remover o func de codigo x
    public static void main(String[] args) {
        //Criar a empresa
        EntityManagerFactory empresa = Persistence.createEntityManagerFactory("empresa");

        //Criar o Entity Manager
        EntityManager em = empresa.createEntityManager();

        //Pesquisar o func que sera removido
        Funcionario funcionario = em.find(Funcionario.class, 1);

        //Chamar o método remover
        em.remove(funcionario);

        em.getTransaction().begin();
        em.getTransaction().commit();

        System.out.println("Funcionario removido!");
    }
}
