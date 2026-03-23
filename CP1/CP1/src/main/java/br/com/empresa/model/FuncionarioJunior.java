package br.com.empresa.model;

@Descricao(descricao = "Tabela de Funcionarios Jr")
public class FuncionarioJunior extends Funcionario{
    public FuncionarioJunior(String nome, int idade, String cargo, double horasTrabalhadas, double ganhoHora, double salarioFinal) {
        super( nome, idade, cargo, horasTrabalhadas, ganhoHora, salarioFinal);
    }

    public FuncionarioJunior() {
    }

    @Override
    public double calcularSalario() {
        return super.calcularSalario();
    }

    public void imprimirInformacao() {
        System.out.println(this.toString());
    }

}
