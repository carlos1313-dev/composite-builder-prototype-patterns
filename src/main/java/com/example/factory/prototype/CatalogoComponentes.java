/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.factory.prototype;

import com.example.factory.composite.ComponenteVehiculo;
import com.example.factory.composite.Modulo;
import com.example.factory.composite.Pieza;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author sangr
 */
// Catálogo de prototipos para componentes base
public class CatalogoComponentes {
    private Map<String, ComponenteVehiculo> prototipos = new HashMap<>();
    
    public CatalogoComponentes() {
        cargarPrototiposBase();
    }
    
    private void cargarPrototiposBase() {
        // Motores base
        prototipos.put("motor.base", new Pieza(
            "Motor Base", 180.5, 3500.00,
            "Motor de 4 cilindros estandar", "Hierro fundido"
        ));
        
        prototipos.put("motor.v6", new Pieza(
            "Motor V6", 220.0, 5800.00,
            "Motor V6 de alto rendimiento", "Aleacion de aluminio"
        ));
        
        prototipos.put("motor.electrico", new Pieza(
            "Motor Electrico", 150.0, 7200.00,
            "Motor electrico de última generacion", "Materiales compuestos"
        ));
        
        // Transmisiones
        prototipos.put("transmision.manual", new Pieza(
            "Transmision Manual 5v", 45.0, 1200.00,
            "Caja manual de 5 velocidades", "Acero"
        ));
        
        prototipos.put("transmision.automatica", new Pieza(
            "Transmision Automatica 8v", 55.0, 2800.00,
            "Caja automatica de 8 velocidades", "Acero reforzado"
        ));
        
        // Sistemas de seguridad
        Modulo seguridadBase = new Modulo(
            "Sistema Seguridad Base", 
            "Airbags frontales y ABS"
        );
        seguridadBase.agregarComponente(new Pieza(
            "Airbags Frontales", 5.0, 800.00,
            "Airbags conductor y acompañante", "Nylon/textil"
        ));
        seguridadBase.agregarComponente(new Pieza(
            "Sistema ABS", 3.5, 450.00,
            "Frenos antibloqueo", "Electronica/metal"
        ));
        prototipos.put("seguridad.base", seguridadBase);
        
        // Paquetes de confort
        Modulo confortBase = new Modulo(
            "Paquete Confort", 
            "Aire acondicionado y elevalunas electricos"
        );
        confortBase.agregarComponente(new Pieza(
            "Aire Acondicionado", 15.0, 950.00,
            "Climatizador manual", "Varios materiales"
        ));
        confortBase.agregarComponente(new Pieza(
            "Elevalunas Electricos", 4.0, 350.00,
            "Ventanillas electricas", "Electronica"
        ));
        prototipos.put("confort.base", confortBase);
        
        // Paquetes de lujo
        Modulo paqueteLujo = new Modulo(
            "Paquete Premium", 
            "Cuero, techo solar y sistema de sonido premium"
        );
        paqueteLujo.agregarComponente(new Pieza(
            "Tapiceraa Cuero", 10.0, 1500.00,
            "Asientos de cuero genuino", "Cuero"
        ));
        paqueteLujo.agregarComponente(new Pieza(
            "Techo Solar", 12.0, 1200.00,
            "Techo solar panoramico", "Vidrio/metal"
        ));
        paqueteLujo.agregarComponente(new Pieza(
            "Sistema Sonido Premium", 8.0, 1800.00,
            "Sistema de audio con 12 altavoces", "Electronica"
        ));
        prototipos.put("lujo.paquete", paqueteLujo);
        
        // Paquete off-road
        Modulo paqueteOffRoad = new Modulo(
            "Paquete Off-Road", 
            "Suspensión reforzada y protecciones"
        );
        paqueteOffRoad.agregarComponente(new Pieza(
            "Suspensión Reforzada", 25.0, 1100.00,
            "Amortiguadores para terreno accidentado", "Acero reforzado"
        ));
        paqueteOffRoad.agregarComponente(new Pieza(
            "Proteccion Carter", 8.0, 280.00,
            "Proteccion inferior del motor", "Acero"
        ));
        paqueteOffRoad.agregarComponente(new Pieza(
            "Gancho Remolque", 5.0, 180.00,
            "Gancho para remolque", "Acero forjado"
        ));
        prototipos.put("offroad.paquete", paqueteOffRoad);
    }
    
    public ComponenteVehiculo getPrototipo(String key) {
        ComponenteVehiculo prototipo = prototipos.get(key);
        return prototipo != null ? prototipo.clonar() : null;
    }
    
    public void agregarPrototipo(String key, ComponenteVehiculo componente) {
        prototipos.put(key, componente);
    }
}
