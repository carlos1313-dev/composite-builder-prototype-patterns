package com.example.factory;

import com.example.factory.builder.DirectorEnsamblaje;
import com.example.factory.composite.ComponenteVehiculo;
import com.example.factory.composite.Modulo;
import com.example.factory.composite.Pieza;
import com.example.factory.ui.Input;
import com.example.factory.ui.Output;
import com.example.factory.ui.UIFactory;
import com.example.factory.ui.console.ConsoleUIFactory;
import com.example.factory.ui.swing.SwingUIFactory;
import org.springframework.boot.SpringApplication;

public class Main {

    public static void main(String[] args) {

        // --- Selección de modo ---
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("Elige el modo de ejecucion:");
        System.out.println("  1. console");
        System.out.println("  2. swing");
        System.out.println("  3. web");
        System.out.print("Modo: ");
        String mode = scanner.nextLine().trim().toLowerCase();
        
        if (mode.equals("web")||mode.equals("3")) {
            System.out.println("Modo web activo. Accede a http://localhost:8080/index.html");
            SpringApplication.run(FactoryApplication.class, args);
            return;
        }

        UIFactory factory = switch (mode) {
            
            case "swing", "2" -> new SwingUIFactory();
            case "console", "1" -> new ConsoleUIFactory();
            
            default -> throw new IllegalArgumentException("Modo invalido: " + mode);
        };

        Input  input  = factory.createInputHandler();
        Output output = factory.createOutputRenderer();
        DirectorEnsamblaje director = new DirectorEnsamblaje();

        // 1. SELECCIÓN DEL VEHÍCULO BASE
        output.render(
            "1. Vehiculo Económico\n2. Vehiculo de Lujo\n3. Vehiculo 4x4",
            "=== COTIZACION DE VEHICULOS ===\nSeleccione el tipo de vehiculo:"
        );
        int tipoVehiculo = leerEntero(input, "Opcion (1-3):", 1, 3);

        String color = input.getInput("Ingrese el color deseado:");

        boolean paqueteOpcional = false;
        if (tipoVehiculo == 2) {
            paqueteOpcional = input.getInput("¿Desea el paquete Premium? (s/n):").trim().equalsIgnoreCase("s");
        } else if (tipoVehiculo == 3) {
            paqueteOpcional = input.getInput("¿Desea el paquete Off-Road? (s/n):").trim().equalsIgnoreCase("s");
        }

        // El Director ensambla el vehículo base via Builder
        Modulo vehiculo = switch (tipoVehiculo) {
            case 1 -> director.crearVehiculoEconomico(color);
            case 2 -> director.crearVehiculoDeLujo(color, paqueteOpcional);
            case 3 -> director.crearVehiculo4x4(color, paqueteOpcional);
            default -> throw new IllegalStateException("Opcion invalida");
        };

        // ─2. Personalizacion, patron composite
        // Aquí el usuario puede seguir agregando Piezas o Módulos al árbol
        output.render("", "=== PERSONALIZACION ===\n¿Desea agregar componentes extra al vehiculo?");

        boolean agregarMas = input.getInput("Agregar componente extra? (s/n):").trim().equalsIgnoreCase("s");

        while (agregarMas) {
            output.render(
                "1. Pieza individual (ej: spoiler, rines, sensor)\n" +
                "2. Modulo completo (ej: sistema de sonido, paquete deportivo)",
                "¿Que tipo de componente desea agregar?"
            );
            int tipoComponente = leerEntero(input, "Opcion (1-2):", 1, 2);

            if (tipoComponente == 1) {
                // ── Agregar una Pieza (hoja del árbol Composite) ──
                String nombre      = input.getInput("Nombre de la pieza:");
                double peso        = leerDecimal(input, "Peso en kg (ej: 2.5):");
                double costo       = leerDecimal(input, "Costo en $ (ej: 300.00):");
                String descripcion = input.getInput("Descripcion:");
                String material    = input.getInput("Material:");

                Pieza pieza = new Pieza(nombre, peso, costo, descripcion, material);
                vehiculo.agregarComponente(pieza);   // ← Composite: add leaf
                output.render("✔ Pieza '" + nombre + "' agregada al vehiculo.", "");

            } else {
                // ── Agregar un Módulo (nodo del árbol Composite) ──
                String nombreModulo = input.getInput("Nombre del modulo (ej: Sistema de Sonido):");
                String descModulo   = input.getInput("Descripción del modulo:");
                Modulo nuevoModulo  = new Modulo(nombreModulo, descModulo);

                output.render("", "Ahora agregue las piezas que componen el modulo '" + nombreModulo + "':");
                boolean agregarPieza = input.getInput("Agregar pieza al modulo? (s/n):").trim().equalsIgnoreCase("s");

                while (agregarPieza) {
                    String nombre      = input.getInput("Nombre de la pieza:");
                    double peso        = leerDecimal(input, "Peso en kg:");
                    double costo       = leerDecimal(input, "Costo en $:");
                    String descripcion = input.getInput("Descripcion:");
                    String material    = input.getInput("Material:");

                    nuevoModulo.agregarComponente(new Pieza(nombre, peso, costo, descripcion, material));
                    agregarPieza = input.getInput("Agregar otra pieza al modulo? (s/n):").trim().equalsIgnoreCase("s");
                }

                vehiculo.agregarComponente(nuevoModulo);  // ← Composite: add subtree
                output.render("✔ Módulo '" + nombreModulo + "' agregado al vehiculo.", "");
            }

            agregarMas = input.getInput("Desea agregar otro componente? (s/n):").trim().equalsIgnoreCase("s");
        }

        // ── 3. COTIZACIÓN FINAL — recorre el árbol Composite ──────────────────
        StringBuilder detalle = new StringBuilder();
        detalle.append("Vehiculo : ").append(vehiculo.getNombre()).append("\n");
        detalle.append("Color    : ").append(color).append("\n");
        detalle.append("------------------------------------------\n");

        // Recorre el árbol Composite llamando a imprimir() en cada nodo
        for (ComponenteVehiculo componente : vehiculo.getComponentes()) {
            detalle.append(construirDetalle(componente, "  "));
        }

        detalle.append("------------------------------------------\n");
        detalle.append(String.format("PESO TOTAL  : %.2f kg%n", vehiculo.getPeso()));
        detalle.append(String.format("COSTO TOTAL : $%.2f%n",   vehiculo.getCosto()));

        output.render(detalle.toString(), "=== COTIZACIoN FINAL ===");
    }

    // ── Recorre el árbol Composite recursivamente para construir el String ──
    private static String construirDetalle(ComponenteVehiculo componente, String indent) {
        StringBuilder sb = new StringBuilder();

        if (componente instanceof Modulo modulo) {
            sb.append(indent).append("📦 ").append(modulo.getNombre())
              .append(" — ").append(modulo.getDescripcion()).append("\n");
            sb.append(indent).append("   Peso: ").append(modulo.getPeso())
              .append(" kg | Costo: $").append(String.format("%.2f", modulo.getCosto())).append("\n");
            // Recursión — baja al siguiente nivel del árbol
            for (ComponenteVehiculo hijo : modulo.getComponentes()) {
                sb.append(construirDetalle(hijo, indent + "   "));
            }
        } else {
            sb.append(indent).append("🔧 ").append(componente.getNombre())
              .append(" | Peso: ").append(componente.getPeso())
              .append(" kg | Costo: $").append(String.format("%.2f", componente.getCosto()))
              .append(" — ").append(componente.getDescripcion()).append("\n");
        }

        return sb.toString();
    }

    // Metodos privados de validación 
    private static int leerEntero(Input input, String prompt, int min, int max) {
        while (true) {
            try {
                int valor = Integer.parseInt(input.getInput(prompt).trim());
                if (valor >= min && valor <= max) return valor;
                input.getInput("Debe ser entre " + min + " y " + max + ". Presione Enter e intente de nuevo.");
            } catch (NumberFormatException e) {
                input.getInput("Entrada inválida. Presione Enter e intente de nuevo.");
            }
        }
    }

    private static double leerDecimal(Input input, String prompt) {
        while (true) {
            try {
                return Double.parseDouble(input.getInput(prompt).trim().replace(",", "."));
            } catch (NumberFormatException e) {
                input.getInput("Numero invalido. Presione Enter e intente de nuevo.");
            }
        }
    }
}
