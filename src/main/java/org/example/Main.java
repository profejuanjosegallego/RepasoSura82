package org.example;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        //ESTRUCTURA DE DATOS JAVA
        //lista (arreglo)
        //hashnap  (dioccionario)


        //para guardar datos
        //variables
        //1. variable primitivas


        //manzana
        String nombre="Manzana";
        Integer precio=5000;
        String descripcion="deliciosa manzana importada";
        Integer codigo=4587986;

        //ARREGLO PRIMITIVO   (el nombre de los arreglos va siempre en plural)
        String[] frutas=new String[5];

        //ARREGLO EVOLUCIONADO DINAMICOS (LISTA)
        ArrayList<String> frutasDos=new ArrayList<>();
        frutasDos.add("Manzana");
        frutasDos.add("Pera");
        frutasDos.add("Sandia");
        System.out.println(frutasDos);

        //arreglo o lista de nombres de clientes (5) --->srtring
        //arreglo o lista de nombres de proveedores (10) --> string
        //arreglo o lista de valores de servicios publicos(5 meses) -->Integer/double


        ArrayList<String> Clientes=new ArrayList<>();
        Clientes.add("Pedro Luis");
        Clientes.add("Alejandro Pitalua");
        Clientes.add("Carlos Muñoz");
        Clientes.add("heidy Gomez");
        Clientes.add("Mery Zapata");
        System.out.println(Clientes);

        ArrayList<String> Proveedores=new ArrayList<>();
        Proveedores.add("Exito");
        Proveedores.add("carulla");
        Proveedores.add("flamingo");
        Proveedores.add("D1");
        Proveedores.add("Ara");
        Proveedores.add("Justo y Bueno");
        Proveedores.add("Cosechas");
        Proveedores.add("Fedex");
        Proveedores.add("BMW");
        Proveedores.add("Dollar City");
        System.out.println(Proveedores);

        ArrayList<Integer> serviciosPublicos=new ArrayList<>();
        Integer Enero=140000;
        Integer Febrero=170000;
        Integer Marzo=130000;
        Integer Abril=115000;
        Integer Mayo=135000;
        Integer Junio=145000;
        System.out.println(serviciosPublicos);
        



    }
}