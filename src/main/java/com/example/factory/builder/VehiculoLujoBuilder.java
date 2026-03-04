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
public class VehiculoLujoBuilder implements VehiculoBuilder {
    private Modulo vehiculo;
    private final String color;
    private final boolean conPaquetePremium;
    private final CatalogoComponentes catalogo;

    public VehiculoLujoBuilder(String color, boolean conPaquetePremium,
                                CatalogoComponentes catalogo) {
        this.color             = color;
        this.conPaquetePremium = conPaquetePremium;
        this.catalogo          = catalogo;
        this.vehiculo          = new Modulo("Vehículo de Lujo",
                                            "Vehículo premium con todas las comodidades");
        this.vehiculo.setFactorEnsamblaje(1.3);
    }

    @Override
    public VehiculoBuilder agregarChasis() {
        vehiculo.agregarComponente(new Pieza(
            "Chasis Premium", 320.0, 3800.00,
            "Chasis de aleación ligera", "Aluminio"
        ));
        return this;
    }

    @Override
    public VehiculoBuilder agregarMotor() {
        vehiculo.agregarComponente(catalogo.getPrototipo("motor.v6"));
        return this;
    }

    @Override
    public VehiculoBuilder agregarTransmision() {
        vehiculo.agregarComponente(catalogo.getPrototipo("transmision.automatica"));
        return this;
    }

    @Override
    public VehiculoBuilder agregarSistemaElectrico() {
        vehiculo.agregarComponente(catalogo.getPrototipo("confort.base"));
        return this;
    }

    @Override
    public VehiculoBuilder agregarInterior() {
        Modulo interior = new Modulo("Interior Premium", "Acabados de lujo");
        interior.agregarComponente(new Pieza(
            "Asientos Cuero", 20.0, 1500.00,
            "Asientos de cuero en color " + color, "Cuero"
        ));
        interior.agregarComponente(new Pieza(
            "Tablero Madera", 3.0, 450.00,
            "Inserciones de madera noble", "Madera"
        ));
        vehiculo.agregarComponente(interior);
        return this;
    }

    @Override
    public VehiculoBuilder agregarSistemaSeguridad() {
        // Clona antes de modificar para no contaminar el prototipo
        ComponenteVehiculo seguridad = catalogo.getPrototipo("seguridad.base");
        if (seguridad instanceof Modulo moduloSeg) {
            moduloSeg.agregarComponente(new Pieza(
                "Airbags Laterales", 2.0, 400.00,
                "Airbags de cortina", "Nylon/textil"
            ));
        }
        vehiculo.agregarComponente(seguridad);
        return this;
    }

    @Override
    public VehiculoBuilder agregarPaqueteOpcional() {
        if (conPaquetePremium) {
            vehiculo.agregarComponente(catalogo.getPrototipo("lujo.paquete"));
        }
        return this;
    }

    @Override
    public Modulo build() {
        return vehiculo;
    }
}
