package br.com.empresa.model;

import javax.persistence.Column;

@Descricao(descricao = "Tabela de Funcionarios Sr")
public class FuncionarioSenior extends Funcionario{

    @Column(name = "BONUS")
    private int bonusPorQuinze;

    public FuncionarioSenior() {
    }

    public int getBonusPorQuinze() {
        return bonusPorQuinze;
    }
    public void setBonusPorQuinze(int bonusPorQuinze) {
        this.bonusPorQuinze = bonusPorQuinze;
    }



    public FuncionarioSenior( String nome, int idade, String cargo, double horasTrabalhadas, double ganhoHora, double salarioFinal, int bonusPorQuinze) {
        super(nome, idade, cargo, horasTrabalhadas, ganhoHora, salarioFinal);
        this.bonusPorQuinze = bonusPorQuinze;
    }

    @Override
    public double calcularSalario() {

        int bonusPorQuinze = (int) (getHorasTrabalhadas() / 15);
        double salarioFinal = (getGanhoHora() * getHorasTrabalhadas()) + (bonusPorQuinze * 100);

        return salarioFinal;
    }

    public void imprimirInformacao() {
        System.out.println(this.toString());
    }

}
