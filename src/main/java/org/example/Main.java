package org.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        /*//Estructuras de datos en java
        //Lista (arreglo)
        //Hashmap (diccionario)

        //variables primitivas

        int precio=5000;
        double peso=2.5;
        boolean estaPodrida=false;
        char letraUno="j";
        char letraDos="u";


        //variables envolturas
        String nombre="Manzana";
        Double pesoNuevo=2.5;
        Integer precioNuevo=5000;

        //Manzana
        String nombre="Manzana";
        Integer precio=5000;
        String descripcion="Manzana deliciosa";
        Integer codigo=4587986;

        //Arreglo primitivo
        String[] frutas=new String[5];*/

        //Arreglo evolucionado (lista)
        System.out.println("\nFrutas");

        ArrayList<String> frutasDos= new ArrayList<>();
        frutasDos.add("Manzana");
        frutasDos.add("Pera");
        frutasDos.add("Sandia");
        System.out.println(frutasDos);

        //Arreglos de nombres de clientes (5)-->String
        System.out.println("\nClientes");

        ArrayList<String> clientes = new ArrayList<>();
        clientes.add("Dilan");
        clientes.add("Juan");
        clientes.add("Carlos");
        clientes.add("Luisa");
        clientes.add("Andres");
        System.out.println(clientes);

        //Arreglo de nombre de proveedores (10)-->String
        System.out.println("\nProveedores");

        ArrayList<String> proveedores = new ArrayList<>();
        proveedores.add("Postobón");
        proveedores.add("Alpina");
        proveedores.add("Colanta");
        proveedores.add("Nutresa");
        proveedores.add("Tigo");
        proveedores.add("Claro");
        proveedores.add("Surtimax");
        proveedores.add("Homecenter");
        proveedores.add("Makro");
        proveedores.add("Alkosto");
        System.out.println(proveedores);

        //Arreglo servicios publicos (5 meses)-->Integer/Double
        System.out.println("\nServicio Públicos");

        ArrayList<Double> serviciosPublicos = new ArrayList<>();
        serviciosPublicos.add(124500.0); 
        serviciosPublicos.add(118900.0);
        serviciosPublicos.add(132300.0);
        serviciosPublicos.add(128700.0);
        serviciosPublicos.add(121400.0);
        System.out.println(serviciosPublicos);


    }
}