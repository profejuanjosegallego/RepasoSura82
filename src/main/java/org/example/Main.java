package org.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        //manzana
        String nombre="manzana";
        Integer precio=5000;
        String descripcion="deliciosa manzana importada";
        Integer codigo=4587986;

        //ARREGLO PRIMITIVO
        String[] frutas=new String[500];


        //ARREGLO EVOLUCIONADO DINAMICOS (LISTA)
        ArrayList<String> frutaDos= new ArrayList<>();
        frutaDos.add("manzana");
        frutaDos.add("pera");
        frutaDos.add("sandia");
        System.out.println(frutaDos);



        //arreglo o listas de nombres de clientes(5)--> string
        //arreglo o listas de nombres de proveedores(10)--> string
        //arreglo o lista de valores de servicios publicos(5 meses)--> integer/double
    }
}