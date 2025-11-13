package org.example;


import java.util.ArrayList;

public class Lista {
public static void main(String[] args) {

    ArrayList<String> clientes = new ArrayList();
    System.out.println("Lista de clientes.");
    clientes.add("Santiago Villa Porras.");
    clientes.add("Maria Camila Lopez.");
    clientes.add("Maria Porras.");
    clientes.add("Byron Villa");
    clientes.add("Khabib Nurmagomedov.");
    System.out.println(clientes);
    System.out.println();

    ArrayList<String> proveedores = new ArrayList<>();
    System.out.println("Lista de proovedores");
    proveedores.add("Importadora Tarara");
    proveedores.add("Luis S.A.S");
    proveedores.add("Porier");
    proveedores.add("Abe Uta");
    proveedores.add("Jeff Hardy");
    proveedores.add("Hielo DLL");
    proveedores.add("UFC");
    proveedores.add("ONE CHAMPIONS");
    proveedores.add("BroBarberss");
    proveedores.add("NWA");
    System.out.println(proveedores);
    System.out.println();

    ArrayList<Integer> servicios = new ArrayList();
    servicios.add(50000);
    servicios.add(62000);
    servicios.add(59000);
    servicios.add(87000);
    servicios.add(92000);
    System.out.println(servicios);

    }
}
