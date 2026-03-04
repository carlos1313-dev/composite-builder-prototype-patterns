/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.factory.web;

/**
 *
 * @author sangr
 */


import com.example.factory.builder.*;
import com.example.factory.composite.*;
import com.example.factory.ui.web.WebUIFactory;
import com.example.factory.ui.web.WebOutputRenderer;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@CrossOrigin(origins = "*")
public class VehicleController {

    @GetMapping("/")
    public String index() {
        return "redirect:/index.html";
    }

    @PostMapping("/ensamblar")
    @ResponseBody
    public String ensamblar(
            @RequestParam String tipoVehiculo,
            @RequestParam String color,
            @RequestParam(defaultValue = "false") boolean paqueteOpcional,
            @RequestParam(required = false) List<String> piezaNombre,
            @RequestParam(required = false) List<Double> piezaPeso,
            @RequestParam(required = false) List<Double> piezaCosto,
            @RequestParam(required = false) List<String> piezaDesc,
            @RequestParam(required = false) List<String> piezaMaterial) {

        // 1. Abstract Factory — familia Web
        DirectorEnsamblaje director = new DirectorEnsamblaje();

        // 2. Builder — construye el vehiculo base segun tipo
        Modulo vehiculo = switch (tipoVehiculo) {
            case "economico" -> director.crearVehiculoEconomico(color);
            case "lujo"      -> director.crearVehiculoDeLujo(color, paqueteOpcional);
            case "4x4"       -> director.crearVehiculo4x4(color, paqueteOpcional);
            default -> throw new IllegalArgumentException("Tipo invalido: " + tipoVehiculo);
        };

        // 3. Composite — agregar piezas extra enviadas desde el frontend
        if (piezaNombre != null) {
            for (int i = 0; i < piezaNombre.size(); i++) {
                vehiculo.agregarComponente(new Pieza(
                    piezaNombre.get(i),
                    piezaPeso  != null && i < piezaPeso.size()    ? piezaPeso.get(i)    : 0,
                    piezaCosto != null && i < piezaCosto.size()   ? piezaCosto.get(i)   : 0,
                    piezaDesc  != null && i < piezaDesc.size()    ? piezaDesc.get(i)    : "",
                    piezaMaterial != null && i < piezaMaterial.size() ? piezaMaterial.get(i) : ""
                ));
            }
        }

        // 4. WebOutputRenderer guarda el resultado
        WebOutputRenderer output = new WebOutputRenderer();
        output.render(construirResumen(vehiculo), "Cotizacion Final");

        // 5. Devolver HTML con el arbol Composite
        return construirHTML(vehiculo, color);
    }

    // Recorre el arbol Composite recursivamente — igual que en consola/swing
    private String construirResumen(ComponenteVehiculo componente) {
        StringBuilder sb = new StringBuilder();
        recorrerArbol(componente, sb, 0);
        return sb.toString();
    }

    private void recorrerArbol(ComponenteVehiculo comp, StringBuilder sb, int nivel) {
        String indent = "  ".repeat(nivel);
        if (comp instanceof Modulo modulo) {
            sb.append(indent).append("[MODULO] ").append(modulo.getNombre())
              .append(" | $").append(String.format("%.2f", modulo.getCosto()))
              .append(" | ").append(modulo.getPeso()).append("kg\n");
            for (ComponenteVehiculo hijo : modulo.getComponentes()) {
                recorrerArbol(hijo, sb, nivel + 1);
            }
        } else {
            sb.append(indent).append("[PIEZA] ").append(comp.getNombre())
              .append(" | $").append(String.format("%.2f", comp.getCosto()))
              .append(" | ").append(comp.getPeso()).append("kg\n");
        }
    }

    // Construye el HTML de respuesta con el arbol y totales
    private String construirHTML(Modulo vehiculo, String color) {
        StringBuilder html = new StringBuilder();

        html.append("<div class='result-card'>")
            .append("<h2>").append(vehiculo.getNombre()).append("</h2>")
            .append("<p class='color-badge'>Color: ").append(color).append("</p>")
            .append("<div class='tree'>");

        for (ComponenteVehiculo comp : vehiculo.getComponentes()) {
            html.append(construirNodoHTML(comp, 0));
        }

        html.append("</div>")
            .append("<div class='totals'>")
            .append("<span>Peso total: <strong>")
            .append(String.format("%.2f", vehiculo.getPeso())).append(" kg</strong></span>")
            .append("<span>Costo total: <strong>$")
            .append(String.format("%.2f", vehiculo.getCosto())).append("</strong></span>")
            .append("</div>")
            .append("</div>");

        return html.toString();
    }

    private String construirNodoHTML(ComponenteVehiculo comp, int nivel) {
        String indent = "&nbsp;".repeat(nivel * 4);
        if (comp instanceof Modulo modulo) {
            StringBuilder sb = new StringBuilder();
            sb.append("<div class='node-modulo'>")
              .append(indent).append("<span class='icon'>&#128230;</span> ")
              .append("<strong>").append(modulo.getNombre()).append("</strong>")
              .append(" <span class='meta'>$")
              .append(String.format("%.2f", modulo.getCosto()))
              .append(" | ").append(modulo.getPeso()).append("kg</span></div>");
            for (ComponenteVehiculo hijo : modulo.getComponentes()) {
                sb.append(construirNodoHTML(hijo, nivel + 1));
            }
            return sb.toString();
        } else {
            return "<div class='node-pieza'>" + indent +
                   "<span class='icon'>&#128295;</span> " +
                   comp.getNombre() +
                   " <span class='meta'>$" + String.format("%.2f", comp.getCosto()) +
                   " | " + comp.getPeso() + "kg | " + comp.getDescripcion() +
                   "</span></div>";
        }
    }
}