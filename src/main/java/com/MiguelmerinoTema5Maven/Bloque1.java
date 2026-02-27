package com.MiguelmerinoTema5Maven;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Bloque1 {
    public static void main(String[] args) {
        System.out.println("*Ejercicio 1\n" +
                "Diseña al menos 7 casos de prueba distintos para el método  calcularPrecioFinal\n" +
                "Para cada uno indica:\n");


        // Caso práctico numero 1 Descuento del 10%
        System.out.println("-Caso práctico-1");
        // Entrada
        int cp1= calcularPrecioFinal(20,10);
        System.out.println("Resultado1-precioBase 20, Descuento 10% = "+cp1);
        System.out.println("Resultado obtenido = " + cp1);
        //Resultado esperado
        System.out.println("Resultado esperado del caso práctico-1= 18");
        // Oráculo
        System.out.println("Oráculo(20 - (20 * 10 / 100) -> 20 - 2 = 18): " + (cp1 == 18 ? "Pasa el test" : "Falla el test") + "\n");


        // Caso práctico numero 2 Descuento del 0%
        System.out.println("-Caso práctico-2");
        // Entrada
        int cp2= calcularPrecioFinal(100,0);
        System.out.println("Resultado1-precioBase 100, Descuento 0% = "+cp2);
        System.out.println("Resultado obtenido = " + cp2);
        //Resultado esperado
        System.out.println("Resultado esperado del caso práctico-2  = 100");
        // Oráculo
        System.out.println("Oráculo(100 - (100 * 0 / 100) -> 100 - 0 = 100): " + (cp2 == 100 ? "Pasa el test" : "Falla el test") + "\n");


        // Caso práctico numero 3 Descuento del 100%
        System.out.println("-Caso práctico-3");
        // Entrada
        int cp3= calcularPrecioFinal(50,100);
        System.out.println("Resultado1-precioBase 100, Descuento 0% = "+cp3);
        System.out.println("Resultado obtenido = " + cp3);
        //Resultado esperado
        System.out.println("Resultado esperado del caso práctico-3  = 0");
        // Oráculo
        System.out.println("Oráculo(50 - (50 * 100 / 100) -> 50 - 50 = 0): " + (cp3 == 0 ? "Pasa el test" : "Falla el test") + "\n");


        // Caso práctico numero 4 Base 0
        System.out.println("-Caso práctico-4");
        // Entrada
        int cp4= calcularPrecioFinal(0,20);
        System.out.println("Resultado1-precioBase 0, Descuento 0% = "+cp4);
        System.out.println("Resultado obtenido = " + cp4);
        //Resultado esperado
        System.out.println("Resultado esperado del caso práctico-4  = 0");
        // Oráculo
        System.out.println("Oráculo(0 - (0 * 20 / 100) -> 0 - 0 = 0): " + (cp4 == 0 ? "Pasa el test" : "Falla el test") + "\n");


        // Caso práctico numero 5 Comprobamos un Descuento que no de un numero entero
        System.out.println("-Caso práctico-5");
        // Entrada
        int cp5= calcularPrecioFinal(15,50);
        System.out.println("Resultado1-precioBase 100, Descuento 0% = "+cp5);
        System.out.println("Resultado obtenido = " + cp5);
        //Resultado esperado
        System.out.println("Resultado esperado del caso práctico-5 =8 o podría ser 7  si trunca el resultado");
        // Oráculo
        System.out.println("Oráculo(15 - (15 * 50 / 100) -> 15 - 7.5 = 7.5. Como es int, Java truncará supuestamente): " + (cp5 == 7 ? "Pasa el test" : "Falla el test") + "\n");


        // Caso práctico numero 6 Comprobamos valores mas altos
        System.out.println("-Caso práctico-6");
        // Entrada
        int cp6= calcularPrecioFinal(2500,35);
        System.out.println("Resultado1-precioBase 2500, Descuento 35% = "+cp6);
        System.out.println("Resultado obtenido = " + cp6);
        //Resultado esperado
        System.out.println("Resultado esperado del caso práctico-6  = 1625");
        // Oráculo
        System.out.println("Oráculo(2500 - (2500 * 50 / 100) -> 2500 - 875 = 1625): " + (cp6 == 1625 ? "Pasa el test" : "Falla el test") + "\n");


        // Caso práctico numero 7 Comprobamos precios bajos con descuentos pequeños
        System.out.println("-Caso práctico-7");
        // Entrada
        int cp7= calcularPrecioFinal(5,1);
        System.out.println("Resultado1-precioBase 5, Descuento 1% = "+cp7);
        System.out.println("Resultado obtenido = " + cp7);
        //Resultado esperado
        System.out.println("Resultado esperado del caso práctico-7 = 4,95");
        // Oráculo
        System.out.println("Oráculo(5 - (5 * 1 / 100) -> 5 - 0,05 = 4,95): " + (cp6 == 4.95 ? "Pasa el test" : "Falla el test") + "\n");

       //Ejercicio 2
        System.out.println("*Ejercicio 2\n" +
                "-Contesta las siguientes preguntas relacionadas con el método calcularPrecioFinal\n" +
                "-¿Qué ocurre si descuento es negativo?\n" +
                "Se le incrementaria el precio, no lo habia testeado, porque al ser para descuentos, no lo pense en ese momento\n"+
                "-¿Y si es mayor que 100?\n" +
                "Saldria un numero negativo\n"+
                "-¿Crees que el método debería permitir valores negativos o mayores que 100?\n"+
                "No deberia de permitirlos, habría que limitar los valores, o controlarlo con excepciones\n");


        //Ejercicio 3
        System.out.println("Ejercicio 3\n" +
        "Propón una mejora del método calcularPrecioFinal que haga que su comportamiento sea más seguro.\n"+
                "Tendriamos que añadirle dos validaciones, una para que el precio no pueda ser negativo, y otra para que el descuento tenga solo los rangos entre 0 y 100"+
                "if (precioBase < 0) {\n" +
                "        throw new IllegalArgumentException(\"El precio base no puede ser negativo: \" + precioBase);\n" +
                "    }\n"+" -Añadiendo estas restriccion controlamos que el precio no sea negativo\n"+
        "if (descuento < 0 || descuento > 100) {\n"+
            "throw new IllegalArgumentException(\"El descuento debe estar entre 0 y 100. Valor recibido: \" + descuento);\n"+
       "}\n"+" -Con esta otra restriccion controlariamos que el rango del descuento sea entre 0 y 100");

    }
    public static int calcularPrecioFinal(int precioBase, int descuento) {
        return precioBase - (precioBase * descuento / 100);
    }

}