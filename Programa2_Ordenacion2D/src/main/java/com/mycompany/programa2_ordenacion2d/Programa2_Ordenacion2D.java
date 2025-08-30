/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa2_ordenacion2d;

/**
 *
 * @author USUARIO
 */
import java.util.Arrays;
public class Programa2_Ordenacion2D {

    // Método para imprimir la matriz
    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            System.out.println(Arrays.toString(fila));
        }
    }

    // Método para ordenar una fila específica
    public static void ordenarFila(int[][] matriz, int fila) {
        if (fila >= 0 && fila < matriz.length) {
            Arrays.sort(matriz[fila]); // Ordena en ascendente
        } else {
            System.out.println("Fila fuera de rango.");
        }
    }

    public static void main(String[] args) {
        // Declaración de matriz 3x3
        int[][] matriz = {
                {34, 12, 56},
                {89, 23, 45},
                {67, 78, 10}
        };

        System.out.println("Matriz original:");
        imprimirMatriz(matriz);

        int filaAOrdenar = 1; // Cambia la fila (0, 1 o 2) para probar

        ordenarFila(matriz, filaAOrdenar);

        System.out.println("\nMatriz con la fila " + filaAOrdenar + " ordenada:");
        imprimirMatriz(matriz);
    }
}