package org.example;

import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {

    //estructura de datos de java
    //lista (arreglo)
    //hashmap (diccionario)

    //para guardar datos
    //variables
    //1. variables permitivas
    //int precio=5000;
    //double peso=2.5;
    //boolean estaPodrida=false;
    //char letraUno='j';

    //2. variables tipo envoltura
    //String nombre="manzana";
    //Double pesoNuevo=2.5;
    //Integer precioNuevo=5000:

    //manzana
    //String nombre="manzana";
    //Integer precio=5000;
    //String descripcion="deliciosa manzana importada";
    //Integer codigo=123456;

    //arreglo primitivo
    //String[] frutas=new String[5];
    //limitado


    //arreglo evolucionado (lista)
    //ArrayList<String> fruticas=new ArrayList<>();
    //fruticas.add("manzana");
    //fruticas.add("pera");
    //fruticas.add("sandia");
    //System.out.println(fruticas);

    //arreglo o lista de nombres de clientes (5)--->String
    //arreglo o lista de nombres de proveedores (10)---String
    //arreglo o lista de valores de servicios publicos (5 meses) ---> Integer/Double

        // Lista de nombres de clientes (5) - String
        ArrayList<String> clientes = new ArrayList<>();
        clientes.add("Juancho");
        clientes.add("Marta");
        clientes.add("Caliche");
        clientes.add("Ana");
        clientes.add("Lucho");
        System.out.println("Lista de clientes: " + clientes);


        // Lista de nombres de proveedores (10) - String
        ArrayList<String> proveedores = new ArrayList<>();
        proveedores.add("Proveedor A");
        proveedores.add("Proveedor B");
        proveedores.add("Proveedor C");
        proveedores.add("Proveedor D");
        proveedores.add("Proveedor E");
        proveedores.add("Proveedor F");
        proveedores.add("Proveedor G");
        proveedores.add("Proveedor H");
        proveedores.add("Proveedor I");
        proveedores.add("Proveedor J");
        System.out.println("Lista de proveedores: " + proveedores);


        // Lista de valores de servicios públicos (5 meses) - Double
        ArrayList<Double> serviciosPublicos = new ArrayList<>();
        serviciosPublicos.add(150.50); // Mes 1
        serviciosPublicos.add(160.75); // Mes 2
        serviciosPublicos.add(145.20); // Mes 3
        serviciosPublicos.add(170.00); // Mes 4
        serviciosPublicos.add(155.30); // Mes 5
        System.out.println("Lista de valores de servicios públicos: " + serviciosPublicos);
    }
}






