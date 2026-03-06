/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PROGRAMAS;

/**
 *
 * @author OPER
 */
import java.util.Scanner;
public class Examenparcial {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nombre;
        int horasdetrabajo;
        double tarifaHora;
        double Sbruto;
        double descto;
        double Sneto;
        System.out.print("Nombre de empleado: ");
        nombre = teclado.nextLine();
        System.out.print("Horas trabajadas: ");
        horasdetrabajo = teclado.nextInt();
        System.out.print("Tarifa por hora: ");
        tarifaHora = teclado.nextDouble();
        Sbruto = horasdetrabajo * tarifaHora;
        descto = Sbruto * 0.13;
        Sneto = Sbruto - descto;
        System.out.println("\nEmpleado: " + nombre);
        System.out.println("Sueldo Bruto: " + Sbruto);
        System.out.println("Descuento (ONP): " + descto);
        
System.out.println("Sueldo Neto: " + Sneto);
    }     
}    

class Modificacion    {
    public static void main(String[] args ){
        System.out.print("Hola con todos...!!!");
    }
}