package TrabalhandoArray;

import javax.swing.JOptionPane;

public class TrabalhandoArray {
    public static void main(String[] args) {
        //array de paises
        String [] paises = new String[4];

        //declarando o array de números
        int[] numeros = new int[10];

        //abastecendo  array de países
        for( int i = 0; i < 4; i++){
            paises[i] = JOptionPane.showInputDialog("Informe um pais: ");

        }

        //listando o array de países
        for (String listaPaises : paises){
            System.out.println(listaPaises);
        }

        String novoPais = "Portugal";
        paises[2] = novoPais;

        //listando o array de países depois de mudar
        for (String listaPaises : paises){
            System.out.println(listaPaises);
        }


        //abastecendo o array de números
        for( int i = 0; i < 10; i++){
            numeros[i] = Integer.parseInt(JOptionPane.showInputDialog("Informe um número"));
        }

        //listando o array de números antes do cálculo
        for( Integer listaNumeros : numeros){
            System.out.println(listaNumeros);
        }

        
        int novoValor = 11;
        numeros[8] = novoValor + 4;

        //listando o array de números depois do cálculo
        for( Integer listaNumeros : numeros){
            System.out.println(listaNumeros);
        }

    }
}
