package com.MiguelmerinoTema5Maven;

public class Bloque2 {
    public static void main(String[] args) {
        System.out.println("*Bloque 2-El cazador de bugs\n\n" +
                "Observa el siguiente método:\n" +
                "public static int maximo(int[] datos) {\n" +
                "    int max = 0;\n" +
                "    for (int i = 0; i < datos.length; i++) {\n" +
                "        if (datos[i] > max) {\n" +
                "            max = datos[i];\n" +
                "        }\n" +
                "    }\n" +
                "    return max;\n" +
                "}\n\n"+"Ejercicio 4\n" +
                "Encuentra al menos 3 entradas de datos donde el método maximo falle.\n" +
                "Para cada entrada indica:\n" +
                "Resultado obtenido\n" +
                "Resultado correcto\n" +
                "Tipo de fallo\n\n");
         // Caso práctico numero 1 que todos sean negativos
                System.out.println("-Caso práctico-1");
        // Resultado obtenido
        int[] datos1 = {-5, -10, -2};
        int cp1 = maximo(datos1);
        System.out.println("Resultado1-= "+cp1);
        System.out.println("Resultado obtenido = " + cp1);
        //Resultado esperado
        System.out.println("Resultado correcto= -2");
        //Tipo de fallo
        System.out.println("Tipo de fallo: Es un fallo de lógica al inicializar en 0 ");
        System.out.println("");


        // Caso práctico numero 2 que no se introduzca ningun numero
        System.out.println("-Caso práctico-2");
        // Resultado obtenido
        int[] datos2 = {};
        int cp2 = maximo(datos2);
        System.out.println("Resultado 2= "+cp2);
        System.out.println("Resultado obtenido = " + cp2);
        //Resultado esperado
        System.out.println("Resultado correcto= Deberia de saltar un error, diciendo que no el array esta vacio");
        //Tipo de fallo
        System.out.println("Tipo de fallo: Es un fallo de diseño porque devuelve 0 en una lista vacia ");
        System.out.println("");


        // Caso práctico numero 3, numeros negativos grandes
        System.out.println("-Caso práctico-3");
        // Resultado obtenido
        int[] datos3 = {-500,-200};
        int cp3 = maximo(datos2);
        System.out.println("Resultado 3= "+cp3);
        System.out.println("Resultado obtenido = " + cp3);
        //Resultado esperado
        System.out.println("Resultado correcto= -200");
        //Tipo de fallo
        System.out.println("Tipo de fallo: Es un fallo de lógica al inicializar en 0 ");
        System.out.println("");

    }
    public static int maximo(int[] datos) {
        int max = 0;
        for (int i = 0; i < datos.length; i++) {
            if (datos[i] > max) {
                max = datos[i];
            }
        }
        return max;
    }
    //Creamos la version con validaciones del metodo
    public static int maximobueno(int[] datos) {
        // Validación para que si no hay datos se indique
        if (datos == null || datos.length == 0) {
            throw new IllegalArgumentException("El array no puede estar vacío o ser nulo");
        }

        // Inicializamos con el primer elemento real, no con 0
        int max = datos[0];

        // Empezamos a comparar desde el segundo elemento (índice 1) porque de primero ya tenemos el 0 para inicializarlo
        for (int i = 1; i < datos.length; i++) {
            if (datos[i] > max) {
                max = datos[i];
            }
        }
        return max;
    }

}
