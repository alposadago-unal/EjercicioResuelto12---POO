/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicioresuelto12;

public class Calculos {
    static double Calcular_salbruto(double horas_trabajadas, double valor_hora){
        double salario_bruto = horas_trabajadas * valor_hora;
        return salario_bruto;
    }
    
    static double Calcular_retencion(double porcentaje_retencion, double salario_bruto){
        double valor_retencion = (porcentaje_retencion/100) * salario_bruto;
        return valor_retencion;
    }
    
    static double Calcular_salneto(double valor_retencion, double salario_bruto){
        double salario_neto = salario_bruto - valor_retencion;
        return salario_neto;
    }
}
