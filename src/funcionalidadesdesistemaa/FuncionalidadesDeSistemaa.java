/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package funcionalidadesdesistemaa;

import java.util.Scanner;

/**
 *
 * @author amqm2
 */
public class FuncionalidadesDeSistemaa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         // Inicializacion de variable de control
        

        Scanner sc = new Scanner(System.in);
        int opcion;
        boolean salir = false;

        // precios y zonas
        
        final int PRECIO_A = 40000;
        final int PRECIO_B = 25000;
        final int PRECIO_C = 10000;

         
        // ciclo while
        
        while (!salir) {
            System.out.println("Bienvenido al Teatro Moro");
            System.out.println("Comprar entrada");
            System.out.println("Salir");
            System.out.print("Selecciona tu opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Selecciona tu zona (A, B o C): ");
                    char zona = sc.next().toUpperCase().charAt(0);

                    int precioBase = 0;
                    if (zona == 'A') {
                        precioBase = PRECIO_A;
                    } else if (zona == 'B') {
                        precioBase = PRECIO_B;
                    } else if (zona == 'C') {
                        precioBase = PRECIO_C;
                    } else {
                        System.out.println("Zona inválida.");
                        continue;
                    }

                    // edad
                    
                    System.out.print("Ingrese su edad: ");
                    int edad = sc.nextInt();

                    if (edad <= 0) {
                        System.out.println("Edad no valida.");
                        continue;
                    }

                    // descuentos
                    
                    double descuento = 0;
                    if (edad < 25) {
                        descuento = 0.10;
                    } else if (edad >= 55) {
                        descuento = 0.15;
                    }

                    // precio final
                    
                    double precioFinal = precioBase;
                    int i = 0;
                    while (i < 1) {
                        precioFinal = precioBase - (precioBase * descuento);
                        i++;
                    }

                    // cuerpo de ciclo
                    
                    System.out.println("Tu Boleta");
                    System.out.println("Ubicacion: Zona " + zona);
                    System.out.println("Precio: $" + precioBase);
                    System.out.println("Descuento aplicado: " + (descuento * 100) + "%");
                    System.out.println("Precio final: $" + precioFinal);

                    break;

                    //fin del proceso
                    
                case 2:
                    salir = true;
                    System.out.println("Gracias por usar el sistema.");
                    break;

                default:
                    System.out.println("Opcion inválida.");
            }
        }
        sc.close();
    }
    
}
