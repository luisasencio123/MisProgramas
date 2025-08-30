/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa1_busqueda2d;

/**
 *
 * @author USUARIO
 */
public class Programa1_Busqueda2D {

    // Método para buscar un valor en la matriz
    public static int[] buscarValor(int[][] matriz, int valor) {
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int col = 0; col < matriz[fila].length; col++) {
                if (matriz[fila][col] == valor) {
                    return new int[]{fila, col}; // Devuelve la posición encontrada
                }
            }
        }
        return new int[]{-1, -1}; // No encontrado
    }

    public static void main(String[] args) {
        // Declaración de matriz 3x3
        int[][] matriz = {
                {10, 20, 30},
                {40, 50, 60},
                {70, 80, 90}
        };

        int valorBuscado = 50; // Cambia el valor para probar

        int[] posicion = buscarValor(matriz, valorBuscado);

        if (posicion[0] != -1) {
            System.out.println("Valor " + valorBuscado + " encontrado en posición: [" 
                               + posicion[0] + ", " + posicion[1] + "]");
        } else {
            System.out.println("Valor " + valorBuscado + " no encontrado en la matriz.");
        }
    }
}