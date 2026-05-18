/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.persona;

/**
 *
 * @author ERIBERTO
 */

public class Main {
    public static void main(String[] args) {
        
        Estudiante estudiante = new Estudiante("Gonzalez Zavaleta Eriberto ", 18, "GOZE20200712", "Tics", 2);
        Docente docente = new Docente("Miguel Escobar Alfonso", 28, "MIEA25199806", "POO", 12000);
        Administrativo administrativo = new Administrativo("Gomez Laura", 53, "GOLO890212", "Recursos Humanos", "Coordinadora");

        
        System.out.println("=== ESTUDIANTE ===");
        estudiante.mostrarDatosEstudiante();

        System.out.println("=== DOCENTE ===");
        docente.mostrarDatosDocente();

        System.out.println("=== ADMINISTRATIVO ===");
        administrativo.mostrarDatosAdministrativo();
    }
}