package br.com.empresa.model;

public class FuncionarioPleno extends Funcionario{


    public FuncionarioPleno(String nome, int idade, String cargo, double horasTrabalhadas, double ganhoHora, double salarioFinal) {
        super(nome, idade, cargo, horasTrabalhadas, ganhoHora, salarioFinal);
    }

    public FuncionarioPleno() {
    }

    @Override
    public double calcularSalario() {
        return super.calcularSalario();
    }

    public void imprimirInformacao() {
        System.out.println(this.toString());
    }
}
