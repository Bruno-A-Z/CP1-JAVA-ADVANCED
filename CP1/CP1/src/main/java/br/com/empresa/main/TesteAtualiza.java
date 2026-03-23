package br.com.empresa.main;

import br.com.empresa.model.Funcionario;

import java.util.Calendar;
import java.util.GregorianCalendar;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class TesteAtualiza {

    public static void main(String[] args) {
        //Instanciar um funcionario com um Id valido
        Funcionario funcionario = new Funcionario("Marcos", 18, "dev", 80, 12, 0);

        //Criar a empresa
        EntityManagerFactory empresa = Persistence.createEntityManagerFactory("empresa");

        //Criar o Entity Manager
        EntityManager em = empresa.createEntityManager();

        //Atualizar o funcionario a no banco de dados
        Funcionario copiaGerenciada = em.merge(funcionario);

        em.getTransaction().begin();
        em.getTransaction().commit();

        copiaGerenciada.setNome("Juliano");

        em.getTransaction().begin();
        em.getTransaction().commit();

        System.out.println("Funcionario atualizado!");
    }
}