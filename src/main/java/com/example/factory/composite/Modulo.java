/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.factory.composite;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author sangr
 */
// Composite - Módulo o subsistema (conjunto de componentes)
public class Modulo implements ComponenteVehiculo {
    private String nombre;
    private String descripcion;
    private List<ComponenteVehiculo> componentes = new ArrayList<>();
    private double factorEnsamblaje = 1.0; // Costo adicional por ensamblaje

    public Modulo(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    // Copy constructor para Prototype (clonación profunda)
    public Modulo(Modulo otro) {
        this.nombre = otro.nombre;
        this.descripcion = otro.descripcion;
        this.factorEnsamblaje = otro.factorEnsamblaje;
        this.componentes = otro.componentes.stream()
                                           .map(ComponenteVehiculo::clonar)
                                           .collect(Collectors.toList());
    }

    public void agregarComponente(ComponenteVehiculo componente) {
        componentes.add(componente);
    }

    public void removerComponente(ComponenteVehiculo componente) {
        componentes.remove(componente);
    }

    public void setFactorEnsamblaje(double factor) {
        this.factorEnsamblaje = factor;
    }

    @Override
    public String getNombre() { return nombre; }

    @Override
    public double getPeso() {
        return componentes.stream()
                         .mapToDouble(ComponenteVehiculo::getPeso)
                         .sum();
    }

    @Override
    public double getCosto() {
        double costoComponentes = componentes.stream()
                                            .mapToDouble(ComponenteVehiculo::getCosto)
                                            .sum();
        return costoComponentes * factorEnsamblaje;
    }

    @Override
    public String getDescripcion() { return descripcion; }

    @Override
    public void imprimir(String indentacion) {
        System.out.println(indentacion + "📦 MÓDULO: " + nombre);
        System.out.println(indentacion + "   " + descripcion);
        System.out.println(indentacion + "   Peso total: " + getPeso() + "kg");
        System.out.println(indentacion + "   Costo total: $" + getCosto());
        System.out.println(indentacion + "   Componentes:");
        
        for (ComponenteVehiculo componente : componentes) {
            componente.imprimir(indentacion + "      ");
        }
    }

    @Override
    public ComponenteVehiculo clonar() {
        return new Modulo(this);
    }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public List<ComponenteVehiculo> getComponentes() { return componentes; }
}
