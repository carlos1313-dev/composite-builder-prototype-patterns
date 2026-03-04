/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.factory.builder;

import com.example.factory.composite.ComponenteVehiculo;
import com.example.factory.composite.Modulo;
import com.example.factory.composite.Pieza;
import com.example.factory.prototype.CatalogoComponentes;

/**
 *
 * @author sangr
 */
public class Vehiculo4x4Builder implements VehiculoBuilder {
    private Modulo vehiculo;
    private final String color;
    private final boolean conPaqueteOffRoad;
    private final CatalogoComponentes catalogo;

    public Vehiculo4x4Builder(String color, boolean conPaqueteOffRoad,
                               CatalogoComponentes catalogo) {
        this.color              = color;
        this.conPaqueteOffRoad  = conPaqueteOffRoad;
        this.catalogo           = catalogo;
        this.vehiculo           = new Modulo("Vehículo 4x4",
                                             "Vehículo todo terreno con tracción integral");
    }

    @Override
    public VehiculoBuilder agregarChasis() {
        vehiculo.agregarComponente(new Pieza(
            "Chasis Reforzado 4x4", 420.0, 4500.00,
            "Chasis de largueros para off-road", "Acero reforzado"
        ));
        return this;
    }

    @Override
    public VehiculoBuilder agregarMotor() {
        // Clona y personaliza — el prototipo original no se toca
        ComponenteVehiculo motor = catalogo.getPrototipo("motor.base"); // ya clona internamente
        if (motor instanceof Pieza pieza) {
            pieza.setNombre("Motor 4x4 Reforzado");
            pieza.setCosto(4200.00);
        }
        vehiculo.agregarComponente(motor);
        return this;
    }

    @Override
    public VehiculoBuilder agregarTransmision() {
        vehiculo.agregarComponente(new Pieza(
            "Transmisión 4x4", 75.0, 3500.00,
            "Caja de cambios con reductora", "Acero reforzado"
        ));
        return this;
    }

    @Override
    public VehiculoBuilder agregarSistemaElectrico() {
        return this; // El 4x4 básico no incluye sistema eléctrico avanzado
    }

    @Override
    public VehiculoBuilder agregarInterior() {
        Modulo interior = new Modulo("Interior Off-Road", "Resistente al agua y barro");
        interior.agregarComponente(new Pieza(
            "Asientos Impermeables", 18.0, 600.00,
            "Asientos de material impermeable en color " + color, "Material sintético"
        ));
        interior.agregarComponente(new Pieza(
            "Piso de Goma", 5.0, 150.00,
            "Revestimiento de goma fácil de limpiar", "Goma"
        ));
        vehiculo.agregarComponente(interior);
        return this;
    }

    @Override
    public VehiculoBuilder agregarSistemaSeguridad() {
        vehiculo.agregarComponente(catalogo.getPrototipo("seguridad.base"));
        return this;
    }

    @Override
    public VehiculoBuilder agregarPaqueteOpcional() {
        if (conPaqueteOffRoad) {
            vehiculo.agregarComponente(catalogo.getPrototipo("offroad.paquete"));
        }
        return this;
    }

    @Override
    public Modulo build() {
        return vehiculo;
    }
}
