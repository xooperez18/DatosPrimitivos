/**
 * Clase principal del proyecto que muestra el uso de de datos primitivos en Java.
 * Muestra un ejemplo con operaciones aritmeticas, lógicas y conversionales.
 * @version 1.0
 * @author Xochitl Pérez Antonel
 *
 */
public class Main {
    /*
     Metodo principal de la aplicación
     */
    public static void main(String[] args) {
        // === Datos Primitivos en Java ===
        //Byte: Entero pequeño  (-128 a 127), ocupa un byte (8bits)
            byte edad = 25;
            System.out.println("Byte edad="+edad);

            //short : Entero Mediano (-32,768 a 32,767) ocupa 2 bytes
        short anio = 2025;
        System.out.println("Short año="+anio);

        //Int entero estándar  (-2,147,483,648 a 2,147,483,667)  ocupa 4 bytes
        int PobalcionCiudad= 15000000;
        System.out.println("Int Población Mundial ="+PobalcionCiudad);

        //long entero muy grande ocupa 8 bytes
        long PoblacionMundial = 8_000_000_000L; //nota la L al final
        System.out.println("Lon Población Mundial ="+PoblacionMundial);

        //float : Número decimal de 32 bits (menos preciso que double)
        float precio = 99.99f; //nota la f al final
        System.out.println("Float precio="+precio);

        //double : Número Decimal de 64 bits (más preciso)
        double pi = 3.141592653589793;
        System.out.println("Double pi="+pi);

        //boolean: Valor lógico true/false
        boolean esJavaGenial = true;
        System.out.println("boolean  es java genial =" +esJavaGenial);

        //==== Operaciones Básicas ===

        int suma = anio - edad; //byte short se convierte en int en operaciones
        System.out.println("\nOperacion suma edad + año ="+ suma);

        double division =  pi/2;
        System.out.println("\nOperacion división: pi / 2 = "+division);

        double multiplicacion = pi * 2;
        System.out.println("\nOperacion Multiplicación: pi * 2 ="+multiplicacion);

        boolean comparacion = PobalcionCiudad > 1_000_000;
        System.out.println("\nLa población de la ciudad mayor a 1,000,000"+ comparacion);

        // Convertir de un tipo a otro (casting)
        int precioEntero = (int) precio; // se trunca la parte decimal de 99.99f se cnvierte a 99
        System.out.println("\nCasting float int , precioEntero"+precioEntero);



    }
}