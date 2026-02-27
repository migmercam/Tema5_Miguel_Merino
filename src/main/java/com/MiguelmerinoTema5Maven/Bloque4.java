package com.MiguelmerinoTema5Maven;

public class Bloque4 {
    public static void main(String[] args) {
    System.out.println("*Bloque 4. Caminos y decisiones\n\n" +
            "A la vista del siguiente método:\n" +
            "public static String clasificarEdad(int edad) {\n" +
            "    if (edad < 0) return \"ERROR\";\n" +
            "    else if (edad < 12) return \"NIÑO\";\n" +
            "    else if (edad < 18) return \"ADOLESCENTE\";\n" +
            "    else return \"ADULTO\";\n" +
            "}\n\n" +
            "Ejercicio 8\n" +
            "Calcula el número mínimo de tests necesarios.\n"+
        "Respuesta: Son necesarios 4 tests (uno por cada camino lógico).\n");
        // Caso práctico numero 1: Camino del ERROR
        System.out.println("-Caso práctico-1 (Camino: edad < 0)");
        String cp1 = clasificarEdad(-5);
        System.out.println("Entrada: edad = -5");
        System.out.println("Resultado obtenido = " + cp1);
        System.out.println("Resultado esperado = ERROR");
        // CORRECCIÓN: Se quitan las barras invertidas innecesarias
        System.out.println("Oráculo: " + (cp1.equals("ERROR") ? "Pasa el test" : "Falla el test") + "\n");

        // Caso práctico numero 2: Camino del NIÑO
        System.out.println("-Caso práctico-2 (Camino: 0 <= edad < 12)");
        String cp2 = clasificarEdad(5);
        System.out.println("Entrada: edad = 5");
        System.out.println("Resultado obtenido = " + cp2);
        System.out.println("Resultado esperado = NIÑO");
        System.out.println("Oráculo: " + (cp2.equals("NIÑO") ? "Pasa el test" : "Falla el test") + "\n");

        // Caso práctico numero 3: Camino del ADOLESCENTE
        System.out.println("-Caso práctico-3 (Camino: 12 <= edad < 18)");
        String cp3 = clasificarEdad(15);
        System.out.println("Entrada: edad = 15");
        System.out.println("Resultado obtenido = " + cp3);
        System.out.println("Resultado esperado = ADOLESCENTE");
        System.out.println("Oráculo: " + (cp3.equals("ADOLESCENTE") ? "Pasa el test" : "Falla el test") + "\n");

        // Caso práctico numero 4: Camino del ADULTO
        System.out.println("-Caso práctico-4 (Camino: edad >= 18)");
        String cp4 = clasificarEdad(25);
        System.out.println("Entrada: edad = 25");
        System.out.println("Resultado obtenido = " + cp4);
        System.out.println("Resultado esperado = ADULTO");
        System.out.println("Oráculo: " + (cp4.equals("ADULTO") ? "Pasa el test" : "Falla el test") + "\n");
    }
    public static String clasificarEdad(int edad) {
        if (edad < 0) {
            return "ERROR";
        } else if (edad < 12) {
            return "NIÑO";
        } else if (edad < 18) {
            return "ADOLESCENTE";
        } else {
            return "ADULTO";
        }
    }
}

