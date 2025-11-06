package org.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        //Manzana
        String nombre="Manzana";
        Integer precio=5000;
        String descripcion="Deliciosa manzana importada";
        Integer codigo=487950;

        //ARREGLO PRIMITIVO
        String[] frutas=new String[500];

        //ARREGLO EVOLUCIONADO DINAMICOS (LISTA)
        ArrayList<String> frutasDos= new ArrayList<>();
        frutasDos.add("Manzana");
        frutasDos.add("Pera");
        frutasDos.add("Sandía");
        System.out.println(frutasDos);

        //Arreglo o lista de nombre de clientes (5) --> String
        ArrayList<String> clientes= new ArrayList<>();
        clientes.add("Ana");
        clientes.add("Carlos");
        clientes.add("Javier");
        clientes.add("Camila");
        clientes.add("Samuel");
        System.out.println(clientes);

        //Arrelgo o lista de nombre de proveedores (10) --> String
        ArrayList<String> proveedores= new ArrayList<>();
        proveedores.add("");
        proveedores.add("");
        proveedores.add("");
        proveedores.add("");
        proveedores.add("");
        proveedores.add("");
        proveedores.add("");
        proveedores.add("");
        proveedores.add("");
        proveedores.add("");
        System.out.println(proveedores);

        //arreglo o lista de valores de servicios públicos (5 meses) -->Integer/Double
        ArrayList<Integer> valorServicios= new ArrayList<>();
        valorServicios.add("500000");
        valorServicios.add("300000");
        valorServicios.add("350000");
        valorServicios.add("300000");
        valorServicios.add("380000");
        System.out.println(valorServicios);

    }
}