package org.example;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    //Clase #6
    public static void main(String[] args) {

        Scanner lecturaTeclado=new Scanner(System.in);
        //Estructura de datos en Java ☕
        //lista (Arreglo) - (Array)
        //hashmap (diccionario)

        //Sirven para guardar algunos datos
        //variables
        //1. variables permitivas
        //int precio=5000;
        //double peso=2.5;
        //boolean estaPodrida=false;
        //char letraUno='j';

        //2. variables tipo envoltura
        //String nombreProducto="manzana";
        //Double pesoNuevoProducto=2.5;
        //Integer precioNuevoProducto=5000:

        //manzana
        //String nombre="manzana";
        //Integer precio=5000;
        //String descripcion="deliciosa manzana importada";
        //Integer codigo=0100011001000001;

        //arreglo primitivo
        //String[] frutas=new String[5];
        //limitado


        //arreglo evolucionado (lista)
        //ArrayList<String> frutillas=new ArrayList<>();
        //frutillas.add("Arandano");
        //frutillas.add("Banana");
        //frutillas.add("Coco");
        //System.out.println(frutillas);

        //Array o lista de nombres de clientes (5)--->String
        //Array o lista de nombres de proveedores (10)---String
        //Array o lista de valores de servicios publicos (5 meses) ---> Integer/Double

        // Nombres de clientes en una lista - (String)
        ArrayList<String> clientesPlanteadosActividad = new ArrayList<>();
        clientesPlanteadosActividad.add("Beñat");
        clientesPlanteadosActividad.add("Draven");
        clientesPlanteadosActividad.add("Yasuo");
        clientesPlanteadosActividad.add("Heraldo");
        clientesPlanteadosActividad.add("Christopher");
        System.out.println("🛎 Listado de clientela: " + clientesPlanteadosActividad);


        // Nombres de proveedores por un listado - (String)
        ArrayList<String> proveedoresServiciosActividad = new ArrayList<>();
        proveedoresServiciosActividad.add("🏦 Proveedor de servicios 0");
        proveedoresServiciosActividad.add("🌃 Proveedor de servicios 1");
        proveedoresServiciosActividad.add("⛺ Proveedor de servicios 2");
        proveedoresServiciosActividad.add("🏛 Proveedor de servicios 3");
        proveedoresServiciosActividad.add("💹 Proveedor de servicios 4");
        proveedoresServiciosActividad.add("🔐 Proveedor de servicios 5");
        proveedoresServiciosActividad.add("📠 Proveedor de servicios 6");
        proveedoresServiciosActividad.add("🎨 Proveedor de servicios 7");
        proveedoresServiciosActividad.add("🛠 Proveedor de servicios 8");
        proveedoresServiciosActividad.add("📡 Proveedor de servicios 9");
        System.out.println("🧭Listado asignado proveedores:  " + proveedoresServiciosActividad);


        // Valores o cortes de servicios públicos del Mes - Double
        ArrayList<Double> serviciosPublicosActividad = new ArrayList<>();
        serviciosPublicosActividad.add(681.232); // Corte del Mes #1
        serviciosPublicosActividad.add(720.530); // Corte del Mes #2
        serviciosPublicosActividad.add(789.333); // Corte del Mes #3
        serviciosPublicosActividad.add(840.999); // Corte del Mes #4
        serviciosPublicosActividad.add(910.010); // Corte del Mes #5
        System.out.println("💾 Lista de valores de servicios públicos: " + serviciosPublicosActividad);


    }
}


