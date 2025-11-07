package org.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        String colorVerde="\u001B[32m";
        String colorMorado="\u001B[35m";
        String colorAmarillo = "\u001B[33m";
        String colorAzul="\u001B[34m";
        String colorRojo="\u001B[31m";

        System.out.println(colorVerde+"-----------------");
        System.out.println("Lista de Frutas 🍇");
        System.out.println("-----------------");


        ArrayList<String> frutas= new ArrayList<>();
        frutas.add("Manzana");
        frutas.add("Pera");
        frutas.add("Sandia");
        System.out.println(frutas);

        System.out.println(colorMorado+"-----------------");
        System.out.println("Lista de Clientes 👤");
        System.out.println("-----------------");

        ArrayList<String> clientes= new ArrayList<>();
        clientes.add("Julio");
        clientes.add("Ana");
        clientes.add("Eimy");
        clientes.add("Isabella");
        clientes.add("Mery");
        System.out.println(clientes);

        System.out.println(colorAmarillo+"-----------------");
        System.out.println("Lista de Proveedores 📦");
        System.out.println("-----------------");

        ArrayList<String> proveedores = new ArrayList<>();
        proveedores.add("BPO Fruits");
        proveedores.add("CFC SAS");
        proveedores.add("Frutiagro S.A.S");
        proveedores.add("Verfrut");
        proveedores.add("IANDA");
        proveedores.add("Frutas Tropicales S en C");
        proveedores.add("Fruandina");
        proveedores.add("Greenyard Fresh Colombia");
        proveedores.add("Andiproducts");
        proveedores.add("Asrai Ltda");
        System.out.println(proveedores);

        System.out.println(colorAzul+"-----------------");
        System.out.println("Resumen Servicios Publicos Ultimos 5 Meses 🧾");
        System.out.println("-----------------");

        ArrayList<String> servicios = new ArrayList<>();
        servicios.add("Junio 2025: Agua=150000, Luz=200000, Gas=80000");
        servicios.add("Julio 2025: Agua=160000, Luz=210000, Gas=85000");
        servicios.add("Agosto 2025: Agua=155000, Luz=205000, Gas=82000");
        servicios.add("Septiembre 2025: Agua=170000, Luz=220000, Gas=90000");
        servicios.add("Octubre 2025: Agua=165000, Luz=215000, Gas=88000");
        servicios.add("Noviembre 2025: Agua=175000, Luz=225000, Gas=92000");
        System.out.println(servicios);

        System.out.println(colorRojo+"-----------------");
        System.out.println("Fin De La Lista :) ");
        System.out.println("-----------------");






        //arreglo o lista de valores o servicios publicos de los ultimos (5 meses)

    }
}

