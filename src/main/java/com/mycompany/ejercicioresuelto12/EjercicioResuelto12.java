/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicioresuelto12;
import java.util.Scanner;

public class EjercicioResuelto12 {

    public static void main(String[] args) {
        Scanner Leer = new Scanner(System.in);
        double horas_trabajadas, valor_hora, porcentaje_retencion;
        
        System.out.println("Ingrese las horas trabajadas: ");
        horas_trabajadas = Leer.nextDouble();
        
        System.out.println("Ingrese el valor de la hora: ");
        valor_hora = Leer.nextDouble();
        
        System.out.println("Ingrese el porcentaje de retención de la fuente: ");
        porcentaje_retencion = Leer.nextDouble();
        
        double salario_bruto = Calculos.Calcular_salbruto(horas_trabajadas, valor_hora);
        double valor_retencion = Calculos.Calcular_retencion(porcentaje_retencion, salario_bruto);
        double salario_neto = Calculos.Calcular_salneto(valor_retencion, salario_bruto);
        
        System.out.println("El valor del salario bruto es de: " + salario_bruto);
        System.out.println("El valor de la retención de la fuente es de: " + valor_retencion);
        System.out.println("El valor del salario neto es de: " + salario_neto);
             
    }
}
