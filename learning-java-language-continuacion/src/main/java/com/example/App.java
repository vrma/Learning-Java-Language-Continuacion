package com.example;

public class App {

    public static void main(String[] args) {

        /**
         * Sentencia break con etiqueta:
         *
         * Ejemplo: A partir de un array bidimensional, es decir, una matriz,
         * buscar la ocurrencia de un valor concreto y mostrar la fila y la
         * columna donde ha sido hallado.
         */
        // Creacion del array bidimensional, es decir, la matriz
        int[][] arrayOfInts = {
            // fila 1
            {1, 2, 3, 4},
            // fila 2
            {5, 6, 7, 8, 9},
            // fila 3
            {10, 11, 12, 13, 14}
        };

        // valor a buscar
        int searchFor = 12;

        // variable que indica si ha sido encontrado el valor buscado o no
        boolean foundit = false;

        int i = 0; // indice de las filas
        int j = 0; // indice de las columnas

        int totalFilas = arrayOfInts.length;

        // La sentencia for mas exterior es para recorrer la filas del array
        search:
        for (i = 0; i <= totalFilas - 1; i++) {
            for (j = 0; j <= arrayOfInts[i].length - 1; j++) {

                if (arrayOfInts[i][j] == searchFor) {
                    foundit = true;
                    break search;
                }
            }
        }

        if (foundit) {
            System.out.println("El valor: " + searchFor + ", ha sido encontrado en la fila: "
                    + (i + 1) + ", columna: " + (j + 1)); 
        }else {
            System.out.println("El valor: " + searchFor + " No ha sido encontrado en el array");
        }

        /* 
    
       Ejercicio: 

       Repetir el ejemplo anterior utilizando sentencias for mejoradas
    
         */
        // Solucion aportada por Javier Jurado
        System.out.println("Solucion de Javier Jurado");

        int[][] lista = {{1, 4, 10}, {5, 20, 10}, {10, 20, 40}};
        int encontrar = 5;
        boolean encontrado = false;

        int porsicionFila = 0;
        int posicionColumna = 0;
        terminado:
        for (int[] x : lista) {
            porsicionFila++;
            for (int y : x) {
                posicionColumna++;
                if (y == encontrar) {
                    encontrado = true;
                    break terminado;
                }
            }
            posicionColumna = 0;
        }
        if (encontrado) {
            System.out.println("Encontrado en la fila " + porsicionFila + " y columna " + posicionColumna);
        } else {
            System.out.println("No encontrado");
        }
    }

}
