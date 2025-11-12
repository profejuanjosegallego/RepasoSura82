package org.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {



        //MANZANA
        String nombre="Manzana";
        Integer precio=5000;
        String descripcion="Deliciosa Manzana importada";
        Integer codigo=4587986;

        //ARREGLO PRIMITIVO
        String [] frutas=new String[5];


        //ARREGLO EVOLUCIONADO (LISTA)
        ArrayList<String> frutasDos=new ArrayList<>();
        frutasDos.add("Manzana");
        frutasDos.add("Peras");
        frutasDos.add("Sandia");
        System.out.println(frutasDos);


        //ARREGLO O LISTA DE NOMBRES DE CLIENTES (5)
        ArrayList<String> clientes=new ArrayList<>();
        clientes.add("Martha Posada");
        clientes.add("Elizabeth Carriazo");
        clientes.add("Carlos Ealo");
        clientes.add("Isabel Lucas");
        clientes.add("Juan Manuel");
        System.out.println(clientes);

        //ARREGLO O LISTA DE NOMBRES DE PROVEEDORES (10)
        ArrayList<String> proveedores=new ArrayList<>();
        proveedores.add("Finca Estrella");
        proveedores.add("Hacienda Doña Luisa");
        proveedores.add("Lacteos Maria");
        proveedores.add("Aviario Amarillo");
        proveedores.add("Finca Venecia");
        System.out.println(proveedores);

        //ARREGLO O LISTA DE VALORES DE SERVICIOS PUBLICOS (ULTIMOS 5 MESES)
        ArrayList<String> meses=new ArrayList<>();
        ArrayList<Integer> valores=new ArrayList<>();

        meses.add("junio");
        valores.add(1300000);

        meses.add("julio");
        valores.add(1450000);

        meses.add("agosto");
        valores.add(1500000);

        meses.add("septiembre");
        valores.add(1470000);

        meses.add("octubre");
        valores.add(1600000);
        System.out.println(meses);
        System.out.println(valores);


            }
}