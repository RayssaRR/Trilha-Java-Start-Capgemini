
package Matrizes;

import javax.swing.*;

public class Matrizes {

    public static void main(String[] args) {

        /* Escreva um algoritmo que solicite ao usuário a entrada de 4 notas
         * para cada aluno, calcular a média dos alunos e exibir em tela.
         * Ao final mostrar a média da turma.
         * Ao lado da média do aluno deve seguir a seguinte regra de negócio.
         * Se média >= 7.5 --> aluno Aprovado
         * Se média >= 5.5 e < 7.5 --> Aluno em Recuperação
         * Se média < 5.5 --> Aluno Reprovado
         */

        // Vetor dos alunos
        String[] alunos = {"JOÃO", "JOSÉ", "MARIA"};

        // Matriz das notas
        float[][] notas = new float[3][4];

        // Para controlar o somatório das notas de cada aluno
        // Para calcular a média do aluno
        float somaNotas, mediaAluno, mediaTurma;

        // Para armazenar o somatório das médias dos alunos
        float somaMediasTurma = 0;

        // Para armazenar o status do aluno e usar para imprimir o boletim
        String statusAluno;

        // Informar as notas dos alunos
        // Laço externo para associar aluno a nota
        for (int i = 0; i < 3; i++) {

            System.out.print("Aluno: " + alunos[i]);

            somaNotas = 0;
            mediaAluno = 0;

            // Laço interno para percorrer as quatro notas de cada aluno
            for (int j = 0; j < 4; j++) {

                notas[i][j] = Float.parseFloat(
                        JOptionPane.showInputDialog(
                                "Informe a nota número: " + (j + 1)
                                        + " do aluno " + alunos[i]
                        )
                );

                somaNotas = somaNotas + notas[i][j];
            }

            // Calcular a média do aluno
            mediaAluno = somaNotas / 4;

            // Verificar a situação do aluno de acordo com a média
            if (mediaAluno >= 7.5) {
                statusAluno = "Aprovado";
            } else if (mediaAluno >= 5.5 && mediaAluno < 7.5) {
                statusAluno = "Em recuperação";
            } else {
                statusAluno = "Reprovado";
            }

            // Acumular as médias dos alunos para calcular a média da turma
            somaMediasTurma = somaMediasTurma + mediaAluno;

            // Impressão do boletim
            System.out.println("\n*********** BOLETIM ***********");
            System.out.println("Aluno: " + alunos[i]);
            System.out.println("Notas: ");

            for (int j1 = 0; j1 < 4; j1++) {
                System.out.println((j1 + 1) + " - " + notas[i][j1]);
            }

            System.out.println("Media: " + mediaAluno + " - " + statusAluno);
        }

        // Média geral da turma
        mediaTurma = somaMediasTurma / alunos.length;

        System.out.println("\n******** RESULTADO DA TURMA ********");
        System.out.println("Média da turma: " + mediaTurma);
    }
}
