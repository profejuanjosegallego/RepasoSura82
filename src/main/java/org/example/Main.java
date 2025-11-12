package org.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        //ejemplo del profesor en clase
        ArrayList<String> frutas = new ArrayList<>();
        frutas.add("Manzana");
        frutas.add("Pera");
        frutas.add("Uva");
        frutas.add("Sandia");

        //arreglo o lista de clientes
        ArrayList<String> clientes = new ArrayList<>();
        clientes.add("Hernando Gomez");
        clientes.add("Claudia Roldan");
        clientes.add("Mariangel Isaza");
        clientes.add("Maria Isabel Muñoz");
        clientes.add("Cristiano Ronaldo Dos Santos");

        //arreglo o lista de nombre de proveedores (10) --> String
        ArrayList<String> proveedores = new ArrayList<>();
        proveedores.add("Colanta");
        proveedores.add("Ramo");
        proveedores.add("Parmalat");
        proveedores.add("CocaCola");
        proveedores.add("Pilsen");
        proveedores.add("Postobon");
        proveedores.add("Bimbo");
        proveedores.add("Mama Ines");
        proveedores.add("Alqueria");
        proveedores.add("Arroz Diana");

        //arreglo o lista de valores de servicios publicos --> Integer
        ArrayList<Integer> servicios = new ArrayList<>();
        servicios.add(235000);
        servicios.add(317000);
        servicios.add(243000);
        servicios.add(410000);
        servicios.add(298000);

        System.out.println("Frutas registradas: " + frutas);
        System.out.println("Clientes registradas: " + clientes);
        System.out.println("Proveedores registradas: " + proveedores);
        System.out.println("Precios por mes: " + servicios);
    }
}