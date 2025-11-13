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
        System.out.println("------------------------------------------");



        //arreglo o listas de nombres de clientes(5)--> string
        ArrayList<String> clientes= new ArrayList<>();
        clientes.add("carlos");
        clientes.add("\npablo");
        clientes.add("\nbartolomeo");
        clientes.add("\nfulano");
        clientes.add("\nandres");
        System.out.println("lista clientes: " + clientes);
        System.out.println("-----------------------------------------");

        //arreglo o listas de nombres de proveedores(10)--> string
        ArrayList<String> proveedores= new ArrayList<>();
        proveedores.add("Distribuciones Andina S.A.S.");
        proveedores.add("\nComercializadora El Roble Ltda.");
        proveedores.add("\nSoluciones Globales del Norte");
        proveedores.add("\nImportadora Mercantil del Caribe");
        proveedores.add("\nProveedora Logística Integral");
        proveedores.add("\nGrupo Industrial Cumbre");
        proveedores.add("\nSuministros Técnicos del Sur");
        proveedores.add("\nAlianza Comercial Antioquia");
        proveedores.add("\nRed de Abastecimiento Total");
        proveedores.add("\nCorporación Multiservicios del Valle");
        System.out.println("lista de proveedores: " + proveedores);
        System.out.println("-----------------------------------------");

        //arreglo o lista de valores de servicios publicos(5 meses)--> integer/double
        ArrayList<Integer> valorServiciosPublicos= new ArrayList<>();
        valorServiciosPublicos.add(750500); //julio
        valorServiciosPublicos.add(365000); //agosto
        valorServiciosPublicos.add(300500); //septiembre
        valorServiciosPublicos.add(479000); //octubre
        valorServiciosPublicos.add(520000); //noviembre
        System.out.println("lista servicios publicos (5 meses): " + valorServiciosPublicos);

    }
}