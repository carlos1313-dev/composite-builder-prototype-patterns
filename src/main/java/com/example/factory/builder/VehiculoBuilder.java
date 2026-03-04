/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.factory.builder;

import com.example.factory.composite.Modulo;

/**
 *
 * @author sangr
 */
public interface VehiculoBuilder {
    VehiculoBuilder agregarChasis();
    VehiculoBuilder agregarMotor();
    VehiculoBuilder agregarTransmision();
    VehiculoBuilder agregarSistemaElectrico();
    VehiculoBuilder agregarInterior();
    VehiculoBuilder agregarSistemaSeguridad();
    VehiculoBuilder agregarPaqueteOpcional();
    Modulo build();
}
