package org.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

      //Manzana
        String nombre="manzana";
        Integer precio=5000;
        String descripcion="Deliciosa manzana";
        Integer codigo=54321;

        //ARREGLO PRIMITIVO
        String[] frutas=new String[5];


        //ARREGLO EVOLUCIONADO (LISTA)

        ArrayList<String> frutasDos= new ArrayList<>();
        frutasDos.add("Manzana");
        frutasDos.add("Pera");
        frutasDos.add("Sandia");
        System.out.println(frutasDos);

        //arreglo de nombres de clientes (5)
        //arreglo o lista de nombres de proveedores (10)
        //arreglo o lista de valores o servicios publicos de los ultimos (5 meses)

    }
}

