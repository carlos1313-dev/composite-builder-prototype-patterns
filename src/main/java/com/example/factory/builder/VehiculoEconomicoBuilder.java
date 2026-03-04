/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.factory.builder;

import com.example.factory.composite.Modulo;
import com.example.factory.composite.Pieza;
import com.example.factory.prototype.CatalogoComponentes;

/**
 *
 * @author sangr
 */
public class VehiculoEconomicoBuilder implements VehiculoBuilder {
    private Modulo vehiculo;
    private final String color;
    private final CatalogoComponentes catalogo;

    public VehiculoEconomicoBuilder(String color, CatalogoComponentes catalogo) {
        this.color   = color;
        this.catalogo = catalogo;
        this.vehiculo = new Modulo("Vehículo Económico", "Vehículo básico de bajo consumo");
    }

    @Override
    public VehiculoBuilder agregarChasis() {
        // El Builder decide qué chasis corresponde a un económico
        vehiculo.agregarComponente(new Pieza(
            "Chasis Económico", 350.0, 2200.00,
            "Chasis monocasco de acero", "Acero"
        ));
        return this;
    }

    @Override
    public VehiculoBuilder agregarMotor() {
        vehiculo.agregarComponente(catalogo.getPrototipo("motor.base"));
        return this;
    }

    @Override
    public VehiculoBuilder agregarTransmision() {
        vehiculo.agregarComponente(catalogo.getPrototipo("transmision.manual"));
        return this;
    }

    @Override
    public VehiculoBuilder agregarSistemaElectrico() {
        // El económico no tiene sistema eléctrico avanzado — se ignora
        return this;
    }

    @Override
    public VehiculoBuilder agregarInterior() {
        vehiculo.agregarComponente(new Pieza(
            "Asientos Tela", 15.0, 350.00,
            "Asientos de tela en color " + color, "Tela"
        ));
        return this;
    }

    @Override
    public VehiculoBuilder agregarSistemaSeguridad() {
        vehiculo.agregarComponente(catalogo.getPrototipo("seguridad.base"));
        return this;
    }

    @Override
    public VehiculoBuilder agregarPaqueteOpcional() {
        // El económico ignora paquetes opcionales
        return this;
    }

    @Override
    public Modulo build() {
        return vehiculo;
    }
}