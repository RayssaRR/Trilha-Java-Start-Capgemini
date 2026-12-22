package construtores;

import construtores.Aluno.STATUS;

public class Construtor {


    public static void main(String[] args) {
        Aluno alu = new Aluno(8, 8 ,8);

        double mediaAlunoFinal = alu.calcularMediaAluno();

        if(mediaAlunoFinal < 6){
            alu.situacaoAluno = STATUS.REPROVADO;
        }else if(mediaAlunoFinal > 6){
            alu.situacaoAluno = STATUS.APROVADO;
        }

        System.out.println(" média do aluno é: " + alu.calcularMediaAluno());
    }
}
