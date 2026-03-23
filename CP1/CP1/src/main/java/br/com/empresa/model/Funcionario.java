package br.com.empresa.model;

import javax.persistence.*;


@Descricao(descricao = "Tabela de Funcionarios Geral")
@Entity
@Table(name = "FUNCIONARIO")
public class Funcionario {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "Funcionario")
    @Column(name = "FUNC_ID")
    private int id;
    @Column(name = "FUNC_NOME")
    private String nome;
    @Transient
    @Column(name = "FUNC_CARGO")
    private String cargo;
    @Transient
    @Column(name = "FUNC_IDADE")
    private int idade;
    @Column(name = "H_TRAB")
    private double horasTrabalhadas;
    @Column(name = "GANHO_H")
    private double ganhoHora;
    @Column(name = "SALARIO")
    private double salarioFinal;

    public Funcionario() {

    }

    public Funcionario(String nome, int idade, String cargo, double horasTrabalhadas, double ganhoHora, double salarioFinal) {
        this.nome = nome;
        this.idade = idade;
        this.cargo = cargo;
        this.horasTrabalhadas = horasTrabalhadas;
        this.ganhoHora = ganhoHora;
        this.salarioFinal = salarioFinal;
    }

//Getters e Setters do Funcionario

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade(){
        return idade;
    }

    public void setIdade(int idade){
        this.idade = idade;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(double horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public double getGanhoHora() {
        return ganhoHora;
    }

    public void setGanhoHora(double ganhoHora) {
        this.ganhoHora = ganhoHora;
    }

    public double getSalarioFinal() {
        return salarioFinal;
    }

    public double calcularSalario() {
        salarioFinal = ganhoHora * horasTrabalhadas;
        return salarioFinal;
    }

    @Override
    public String toString() {
        return "Nome: " + getNome() +
                "\nIdade:" + getIdade() +
                "\nCargo: " + getCargo() +
                "\nHoras Trabalhadas: " + getHorasTrabalhadas() +
                "\nGanho por Hora: " + getGanhoHora() +
                "\nSalario Final: " + calcularSalario();
    }

    public void imprimirInformacao() {
        System.out.println(this.toString());
    }
//↑ Metodo que calcula qual vai ser o Salário Final(Auto Explicativo) e substitui o setSalarioFinal ↑

}