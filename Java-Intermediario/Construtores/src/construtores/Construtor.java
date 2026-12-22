package construtores;

import construtores.Aluno.MATRICULA;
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

        //USA ENUM MATRICULA
        alu.situacaoMatricula = MATRICULA.MATRICULADO;
        System.out.println("O aluno está: " + alu.situacaoMatricula);
    }
}
