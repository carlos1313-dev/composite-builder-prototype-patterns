/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.factory.composite;

/**
 *
 * @author sangr
 */
public interface ComponenteVehiculo {
    String getNombre();
    double getPeso();
    double getCosto();
    String getDescripcion();
    void imprimir(String indentacion);
    
    // Método para clonación (Prototype)
    ComponenteVehiculo clonar();
}
