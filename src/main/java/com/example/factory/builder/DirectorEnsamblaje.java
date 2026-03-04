/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.factory.builder;

import com.example.factory.composite.Modulo;
import com.example.factory.prototype.CatalogoComponentes;

/**
 *
 * @author sangr
 */
public class DirectorEnsamblaje {
    private final CatalogoComponentes catalogo;

    public DirectorEnsamblaje() {
        this.catalogo = new CatalogoComponentes();
    }

    public Modulo crearVehiculoEconomico(String color) {
        VehiculoBuilder builder = new VehiculoEconomicoBuilder(color, catalogo);
        return builder.agregarChasis()
                      .agregarMotor()
                      .agregarTransmision()
                      .agregarSistemaSeguridad()
                      .agregarInterior()
                      .agregarPaqueteOpcional()
                      .build();
    }

    public Modulo crearVehiculoDeLujo(String color, boolean conPaquetePremium) {
        VehiculoBuilder builder = new VehiculoLujoBuilder(color, conPaquetePremium, catalogo);
        return builder.agregarChasis()
                      .agregarMotor()
                      .agregarTransmision()
                      .agregarSistemaElectrico()
                      .agregarSistemaSeguridad()
                      .agregarInterior()
                      .agregarPaqueteOpcional()
                      .build();
    }

    public Modulo crearVehiculo4x4(String color, boolean conPaqueteOffRoad) {
        VehiculoBuilder builder = new Vehiculo4x4Builder(color, conPaqueteOffRoad, catalogo);
        return builder.agregarChasis()
                      .agregarMotor()
                      .agregarTransmision()
                      .agregarSistemaSeguridad()
                      .agregarInterior()
                      .agregarPaqueteOpcional()
                      .build();
    }
}
