package ArrayListCarros;

import javax.swing.*;
import java.util.ArrayList;

public class ArrayListCarros {

    public static void main(String[] args) {
        ArrayList<String> carros  =new ArrayList<>();

        //Adicionando Carros ao Arraylist
        carros.add("KOMBI");
        carros.add("JAGUAR");
        carros.add("BMW");
        carros.add("MERCEDES");
        carros.add("FUSCA");
        carros.add("VECTRA");
        carros.add("SANDERO");

        //mostrar array
        System.out.println(carros);

        //Substituir FUSCA por MITSUBISHI
        carros.set(4, "MITSUBISHI");

        //Mostrar array
        System.out.println(carros);

        //Remover VECTRA
        carros.remove("VECTRA");
        System.out.println(carros);

        //Adicionando Carros ao arraylist com JOPtionPane
        carros.add(JOptionPane.showInputDialog("Informe a marca do carro"));

        //mostrar o array
        System.out.println(carros);

        //Esvaziando o array
        /*carros.clear();
        //mostra o array
        System.out.println(carros);

        //Verificar se o array está vazio
        if(carros.isEmpty()){
            System.out.println("Nenhum carro encontrado");
        }*/

        System.out.println(carros.size());

        if(carros.contains("BMW M3")){
            //Substituindo quando não sabe a posição
            for(int i = 0; i< carros.size(); i++){
                if("BMW M3".equals(carros.get(i))){
                    carros.set(i, "BUGATTI");
                    break;
                }
            }
        }else{
            System.out.println("Não encontrei o argumento pesquisado");
        }
        System.out.println(carros);

    }
}
