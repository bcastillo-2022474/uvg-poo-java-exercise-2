/*
 * Programador: Joao
 * Descripción: Clase principal que maneja la interfaz de usuario del sistema de reservas
 * Fecha de creación: 25/08/2025
 * Fecha de última modificación: 25/08/2025
 */
package vista;

import controlador.SistemaReservas;
import modelo.*;
import java.util.Scanner;

public class Principal {
    private SistemaReservas sistema;
    private Scanner scanner;
    
    public Principal() {
        this.sistema = new SistemaReservas();
        this.scanner = new Scanner(System.in);
    }
    
    public static void main(String[] args) {
        Principal app = new Principal();
        app.ejecutar();
    }
    
    public void ejecutar() {
        System.out.println("=== SISTEMA DE RESERVAS DE SALONES ===");
        System.out.println("Centro de Eventos - Bienvenido\n");
        
        int opcion = 0;
        do {
            mostrarMenu();
            System.out.print("Seleccione una opción: ");
            
            try {
                opcion = Integer.parseInt(scanner.nextLine());
                procesarOpcion(opcion);
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido.");
            }
            
            if (opcion != 8) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
            }
            
        } while (opcion != 8);
        
        salir();
    }
    
    public void mostrarMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           MENÚ PRINCIPAL");
        System.out.println("=".repeat(50));
        System.out.println("1. Registrar nuevo salón");
        System.out.println("2. Ingresar solicitud de evento");
        System.out.println("3. Consultar disponibilidad de salones");
        System.out.println("4. Ver reservas realizadas");
        System.out.println("5. Ver lista de espera");
        System.out.println("6. Confirmar reserva");
        System.out.println("7. Ver estadísticas del sistema");
        System.out.println("8. Salir del sistema");
        System.out.println("=".repeat(50));
    }
    
    private void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                registrarSalon();
                break;
            case 2:
                ingresarSolicitud();
                break;
            case 3:
                consultarDisponibilidad();
                break;
            case 4:
                mostrarReservas();
                break;
            case 5:
                mostrarListaEspera();
                break;
            case 6:
                confirmarReserva();
                break;
            case 7:
                mostrarEstadisticas();
                break;
            case 8:
                System.out.println("Saliendo del sistema...");
                break;
            default:
                System.out.println("Opción inválida. Por favor seleccione una opción del 1 al 8.");
        }
    }
    
    public void registrarSalon() {
        System.out.println("\n--- REGISTRAR NUEVO SALÓN ---");
        
        try {
            System.out.print("Número del salón: ");
            int numero = Integer.parseInt(scanner.nextLine());
            
            System.out.println("Tipo de salón:");
            System.out.println("1. Pequeño");
            System.out.println("2. Mediano");
            System.out.println("3. Grande");
            System.out.print("Seleccione tipo (1-3): ");
            int tipoOpcion = Integer.parseInt(scanner.nextLine());
            
            TipoSalon tipo;
            switch (tipoOpcion) {
                case 1: tipo = TipoSalon.PEQUEÑO; break;
                case 2: tipo = TipoSalon.MEDIANO; break;
                case 3: tipo = TipoSalon.GRANDE; break;
                default:
                    System.out.println("Tipo inválido. Se asignará tipo Pequeño por defecto.");
                    tipo = TipoSalon.PEQUEÑO;
            }
            
            System.out.print("Capacidad máxima de personas: ");
            int capacidad = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Costo por hora ($): ");
            double costo = Double.parseDouble(scanner.nextLine());
            
            Salon nuevoSalon = new Salon(numero, tipo, capacidad, costo);
            
            if (sistema.agregarSalon(nuevoSalon)) {
                System.out.println("Salón registrado exitosamente:");
                System.out.println(nuevoSalon.toString());
            } else {
                System.out.println("Error: No se pudo registrar el salón. Capacidad máxima alcanzada.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Ingrese valores numéricos válidos.");
        }
    }
    
    public void ingresarSolicitud() {
        System.out.println("\n--- NUEVA SOLICITUD DE EVENTO ---");
        
        try {
            System.out.print("Nombre del encargado: ");
            String encargado = scanner.nextLine();
            
            System.out.print("Nombre del evento: ");
            String nombreEvento = scanner.nextLine();
            
            System.out.println("Tipo de evento:");
            System.out.println("1. Normal");
            System.out.println("2. VIP");
            System.out.print("Seleccione tipo (1-2): ");
            int tipoOpcion = Integer.parseInt(scanner.nextLine());
            
            TipoEvento tipoEvento = (tipoOpcion == 2) ? TipoEvento.VIP : TipoEvento.NORMAL;
            
            System.out.print("Fecha del evento (dd/mm/yyyy): ");
            String fecha = scanner.nextLine();
            
            System.out.print("Hora de inicio (HH:MM): ");
            String horaInicio = scanner.nextLine();
            
            System.out.print("Hora de finalización (HH:MM): ");
            String horaFin = scanner.nextLine();
            
            System.out.print("Cantidad de personas: ");
            int cantidadPersonas = Integer.parseInt(scanner.nextLine());
            
            System.out.print("¿El depósito está pagado? (s/n): ");
            boolean depositoPagado = scanner.nextLine().toLowerCase().startsWith("s");
            
            Evento nuevoEvento = new Evento(encargado, nombreEvento, tipoEvento, fecha, 
                                          horaInicio, horaFin, cantidadPersonas);
            nuevoEvento.setDepositoPagado(depositoPagado);
            
            System.out.println("\nProcesando solicitud...");
            String resultado = sistema.procesarSolicitud(nuevoEvento);
            System.out.println(resultado);
            
            System.out.println("\nDetalles del evento ingresado:");
            System.out.println(nuevoEvento.toString());
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Ingrese valores numéricos válidos.");
        } catch (Exception e) {
            System.out.println("Error: Verifique que todos los datos estén correctos.");
        }
    }
    
    public void consultarDisponibilidad() {
        System.out.println("\n--- DISPONIBILIDAD DE SALONES ---");
        
        Salon[] salones = sistema.getSalones();
        
        if (salones.length == 0) {
            System.out.println("No hay salones registrados en el sistema.");
            return;
        }
        
        System.out.println("Estado actual de todos los salones:");
        System.out.println("-".repeat(80));
        
        for (Salon salon : salones) {
            System.out.println(salon.toString());
        }
        
        System.out.println("\nSalones disponibles para reserva:");
        System.out.println("-".repeat(80));
        
        boolean hayDisponibles = false;
        for (Salon salon : salones) {
            if (salon.isDisponible()) {
                System.out.println("✓ " + salon.toString());
                hayDisponibles = true;
            }
        }
        
        if (!hayDisponibles) {
            System.out.println("No hay salones disponibles en este momento.");
        }
    }
    
    public void mostrarReservas() {
        System.out.println("\n--- RESERVAS REALIZADAS ---");
        
        Reserva[] reservas = sistema.getReservas();
        
        if (reservas.length == 0) {
            System.out.println("No hay reservas registradas.");
            return;
        }
        
        System.out.println("Total de reservas: " + reservas.length);
        System.out.println("-".repeat(100));
        
        for (int i = 0; i < reservas.length; i++) {
            System.out.println((i + 1) + ". " + reservas[i].toString());
            System.out.println("   Evento: " + reservas[i].getEvento().toString());
            System.out.println("-".repeat(100));
        }
    }
    
    public void mostrarListaEspera() {
        System.out.println("\n--- LISTA DE ESPERA ---");
        
        String listaEspera = sistema.getListaEspera().mostrarLista();
        System.out.println(listaEspera);
    }
    
    public void confirmarReserva() {
        System.out.println("\n--- CONFIRMAR RESERVA ---");
        
        Reserva[] reservas = sistema.getReservas();
        
        if (reservas.length == 0) {
            System.out.println("No hay reservas para confirmar.");
            return;
        }
        
        System.out.println("Reservas pendientes de confirmación:");
        System.out.println("-".repeat(80));
        
        boolean hayPendientes = false;
        for (int i = 0; i < reservas.length; i++) {
            if (!reservas[i].isConfirmada()) {
                System.out.println((i + 1) + ". " + reservas[i].toString());
                hayPendientes = true;
            }
        }
        
        if (!hayPendientes) {
            System.out.println("No hay reservas pendientes de confirmación.");
            return;
        }
        
        try {
            System.out.print("\nIngrese el número de la reserva a confirmar: ");
            int numeroReserva = Integer.parseInt(scanner.nextLine()) - 1;
            
            if (sistema.confirmarReserva(numeroReserva)) {
                System.out.println("Reserva confirmada exitosamente.");
            } else {
                System.out.println("Error: No se pudo confirmar la reserva.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Ingrese un número válido.");
        }
    }
    
    public void mostrarEstadisticas() {
        System.out.println("\n--- ESTADÍSTICAS DEL SISTEMA ---");
        System.out.println(sistema.generarEstadisticas());
    }
    
    public void salir() {
        System.out.println("\nGracias por usar el Sistema de Reservas de Salones.");
        System.out.println("¡Hasta pronto!");
        scanner.close();
    }
}