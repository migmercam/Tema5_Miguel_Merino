package com.MiguelmerinoTema5Maven;

public class Bloque3 {
    public static void main(String[] args) {
        System.out.println("*Bloque 3 - Diseña el oráculo\n\n" +
                "Observa el siguiente método:\n" +
                "public static int[] ordenar(int[] datos) {\n" +
                "    // algoritmo desconocido\n" +
                "}\n\n");

        System.out.println("Ejercicio 6\n\n" +
                "Define 3 propiedades que siempre debe cumplir el resultado del método ordenar:\n");
        System.out.println("1. Propiedad de Orden: Para todo elemento en la posición i, " +
                "datos[i] <= datos[i+1]. El array debe ser monótono ascendente.");
        System.out.println("2. Propiedad de Permutación: El array resultante debe tener exactamente " +
                "los mismos elementos que el array original (misma frecuencia de valores).");
        System.out.println("3. Propiedad de Tamaño: La longitud del array resultante (datos.length) " +
                "debe ser idéntica a la longitud del array original.\n");

        System.out.println("Ejercicio 7\n\n" +
                "Explica por qué es mejor usar oráculos por propiedades que valores concretos:\n");
        System.out.println("Es mejor por tres razones :");
        System.out.println("- Escalabilidad: Un oráculo de propiedades sirve para cualquier array " +
                "(de 10 elementos o de 1 millón), mientras que los valores concretos hay que calcularlos a mano uno a uno.");
        System.out.println("- Generalización: Permite detectar errores en casos que no habíamos previsto " +
                "específicamente (por ejemplo, si el algoritmo borra duplicados por error).");
        System.out.println("- Automatización: Es mucho más fácil programar un 'test' que verifique si " +
                "un array está ordenado que programar un test que compare contra una lista fija.");
    }
    }

