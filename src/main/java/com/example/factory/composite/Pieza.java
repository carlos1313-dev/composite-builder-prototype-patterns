/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.factory.composite;

/**
 *
 * @author sangr
 */
// Leaf - Componente simple (pieza individual)
public class Pieza implements ComponenteVehiculo {
    private String nombre;
    private double peso;
    private double costo;
    private String descripcion;
    private String material;
    private String numeroSerie;

    public Pieza(String nombre, double peso, double costo, 
                 String descripcion, String material) {
        this.nombre = nombre;
        this.peso = peso;
        this.costo = costo;
        this.descripcion = descripcion;
        this.material = material;
        this.numeroSerie = generarNumeroSerie();
    }

    // Copy constructor para Prototype
    public Pieza(Pieza otra) {
        this.nombre = otra.nombre;
        this.peso = otra.peso;
        this.costo = otra.costo;
        this.descripcion = otra.descripcion;
        this.material = otra.material;
        this.numeroSerie = generarNumeroSerie(); // Nuevo número de serie
    }

    private String generarNumeroSerie() {
        return "PIE-" + System.currentTimeMillis() + "-" + 
               (int)(Math.random() * 1000);
    }

    @Override
    public String getNombre() { return nombre; }

    @Override
    public double getPeso() { return peso; }

    @Override
    public double getCosto() { return costo; }

    @Override
    public String getDescripcion() { return descripcion; }

    @Override
    public void imprimir(String indentacion) {
        System.out.println(indentacion + "🔧 " + nombre + 
                         " | Peso: " + peso + "kg | Costo: $" + costo +
                         " | Material: " + material);
        System.out.println(indentacion + "   Serie: " + numeroSerie);
        System.out.println(indentacion + "   " + descripcion);
    }

    @Override
    public ComponenteVehiculo clonar() {
        return new Pieza(this);
    }

    // Métodos para modificar después de clonar
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setMaterial(String material) { this.material = material; }
    public void setCosto(double costo) { this.costo = costo; }
}
