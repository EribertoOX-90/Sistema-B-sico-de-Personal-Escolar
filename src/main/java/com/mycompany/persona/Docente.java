/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.persona;

/**
 *
 * @author ERIBERTO
 */
public class Docente extends Persona {
    private String materia;
    private double sueldo;

    
    public Docente(String nombre, int edad, String curp, String materia, double sueldo) {
        super(nombre, edad, curp);
        this.materia = materia;
        this.sueldo = sueldo;
    }

    
    public void mostrarDatosDocente() {
        super.mostrarDatos();
        System.out.println("Materia: " + materia);
        System.out.println("Sueldo: " + sueldo);
    }
}