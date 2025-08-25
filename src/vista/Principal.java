/*
 * Programador: Joao
 * Descripción: Clase principal que maneja la interfaz de usuario del sistema de reservas (Swing)
 */
package vista;

import controlador.SistemaReservas;
import modelo.*;

import javax.swing.*;
import java.awt.*;

public class Principal extends JFrame {
    private final SistemaReservas sistema;

    private final JTextArea salida;

    public Principal() {
        super("Sistema de Reservas de Salones");
        this.sistema = new SistemaReservas();
        this.salida = new JTextArea(18, 80);
        inicializarUI();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Principal frame = new Principal();
            frame.setVisible(true);
        });
    }

    private void inicializarUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        // Área de salida (lectura)
        salida.setEditable(false);
        salida.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(salida);

        // Panel de botones (acciones)
        JPanel acciones = new JPanel(new GridLayout(0, 1, 6, 6));
        acciones.add(crearBoton("Registrar salón", this::registrarSalon));
        acciones.add(crearBoton("Ingresar solicitud", this::ingresarSolicitud));
        acciones.add(crearBoton("Consultar disponibilidad", this::consultarDisponibilidad));
        acciones.add(crearBoton("Ver reservas", this::mostrarReservas));
        acciones.add(crearBoton("Ver lista de espera", this::mostrarListaEspera));
        acciones.add(crearBoton("Confirmar reserva", this::confirmarReserva));
        acciones.add(crearBoton("Ver estadísticas", this::mostrarEstadisticas));
        acciones.add(crearBoton("Salir", this::salir));

        JPanel contenedor = new JPanel(new BorderLayout(10, 10));
        contenedor.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        contenedor.add(scroll, BorderLayout.CENTER);
        contenedor.add(acciones, BorderLayout.EAST);

        setContentPane(contenedor);
        escribir("=== SISTEMA DE RESERVAS DE SALONES ===\nCentro de Eventos - Bienvenido\n");
    }

    private JButton crearBoton(String texto, Runnable handler) {
        JButton b = new JButton(texto);
        b.addActionListener(e -> handler.run());
        return b;
    }

    private void escribir(String texto) {
        salida.append(texto);
        if (!texto.endsWith("\n")) salida.append("\n");
        salida.setCaretPosition(salida.getDocument().getLength());
    }

    // === Acciones del UI ===
    private void registrarSalon() {
        try {
            String numeroStr = JOptionPane.showInputDialog(this, "Número del salón:");
            if (numeroStr == null) return; // cancelado
            int numero = Integer.parseInt(numeroStr.trim());

            String[] opcionesTipo = {"Pequeño", "Mediano", "Grande"};
            String tipoElegido = (String) JOptionPane.showInputDialog(this, "Tipo de salón:", "Tipo",
                    JOptionPane.QUESTION_MESSAGE, null, opcionesTipo, opcionesTipo[0]);
            if (tipoElegido == null) return;
            TipoSalon tipo = switch (tipoElegido) {
                case "Mediano" -> TipoSalon.MEDIANO;
                case "Grande" -> TipoSalon.GRANDE;
                default -> TipoSalon.PEQUEÑO;
            };

            String capStr = JOptionPane.showInputDialog(this, "Capacidad máxima de personas:");
            if (capStr == null) return;
            int capacidad = Integer.parseInt(capStr.trim());

            String costoStr = JOptionPane.showInputDialog(this, "Costo por hora ($):");
            if (costoStr == null) return;
            double costo = Double.parseDouble(costoStr.trim());

            Salon nuevoSalon = new Salon(numero, tipo, capacidad, costo);
            if (sistema.agregarSalon(nuevoSalon)) {
                escribir("Salón registrado: " + nuevoSalon);
                JOptionPane.showMessageDialog(this, "Salón registrado exitosamente.");
            } else {
                JOptionPane.showMessageDialog(this, "Capacidad máxima de salones alcanzada.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese valores numéricos válidos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ingresarSolicitud() {
        try {
            String encargado = input("Nombre del encargado:");
            if (encargado == null) return;
            String nombreEvento = input("Nombre del evento:");
            if (nombreEvento == null) return;

            String[] tipos = {"Normal", "VIP"};
            String t = (String) JOptionPane.showInputDialog(this, "Tipo de evento:", "Tipo de evento",
                    JOptionPane.QUESTION_MESSAGE, null, tipos, tipos[0]);
            if (t == null) return;
            TipoEvento tipoEvento = t.equals("VIP") ? TipoEvento.VIP : TipoEvento.NORMAL;

            String fecha = input("Fecha del evento (dd/mm/yyyy):");
            if (fecha == null) return;
            String horaInicio = input("Hora de inicio (HH:MM):");
            if (horaInicio == null) return;
            String horaFin = input("Hora de finalización (HH:MM):");
            if (horaFin == null) return;
            String cantStr = input("Cantidad de personas:");
            if (cantStr == null) return;
            int cantidadPersonas = Integer.parseInt(cantStr.trim());

            int dep = JOptionPane.showConfirmDialog(this, "¿El depósito está pagado?", "Depósito",
                    JOptionPane.YES_NO_OPTION);
            boolean depositoPagado = dep == JOptionPane.YES_OPTION;

            Evento nuevoEvento = new Evento(encargado, nombreEvento, tipoEvento, fecha, horaInicio, horaFin, cantidadPersonas);
            nuevoEvento.setDepositoPagado(depositoPagado);

            String resultado = sistema.procesarSolicitud(nuevoEvento);
            escribir("Solicitud: " + nuevoEvento);
            escribir(resultado);
            JOptionPane.showMessageDialog(this, resultado);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese valores numéricos válidos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: Verifique que los datos estén correctos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void consultarDisponibilidad() {
        Salon[] salones = sistema.getSalones();
        if (salones == null || salones.length == 0) {
            escribir("No hay salones registrados en el sistema.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("--- DISPONIBILIDAD DE SALONES ---\n");
        for (Salon salon : salones) {
            sb.append(salon).append('\n');
        }
        sb.append("\nSalones disponibles:\n");
        boolean hay = false;
        for (Salon salon : salones) {
            if (salon.isDisponible()) {
                sb.append("✓ ").append(salon).append('\n');
                hay = true;
            }
        }
        if (!hay) sb.append("No hay salones disponibles en este momento.\n");
        escribir(sb.toString());
    }

    private void mostrarReservas() {
        Reserva[] reservas = sistema.getReservas();
        if (reservas == null || reservas.length == 0) {
            escribir("No hay reservas registradas.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("--- RESERVAS REALIZADAS (" ).append(reservas.length).append(") ---\n");
        for (int i = 0; i < reservas.length; i++) {
            sb.append(i + 1).append(". ").append(reservas[i]).append('\n');
            sb.append("   Evento: ").append(reservas[i].getEvento()).append('\n');
        }
        escribir(sb.toString());
    }

    private void mostrarListaEspera() {
        String lista = sistema.getListaEspera().mostrarLista();
        escribir("--- LISTA DE ESPERA ---\n" + lista);
    }

    private void confirmarReserva() {
        Reserva[] reservas = sistema.getReservas();
        if (reservas == null || reservas.length == 0) {
            JOptionPane.showMessageDialog(this, "No hay reservas para confirmar.");
            return;
        }
        // Construimos opciones con índices de reservas no confirmadas
        java.util.List<String> opciones = new java.util.ArrayList<>();
        java.util.List<Integer> indices = new java.util.ArrayList<>();
        for (int i = 0; i < reservas.length; i++) {
            if (!reservas[i].isConfirmada()) {
                opciones.add((i + 1) + ": " + reservas[i].toString());
                indices.add(i);
            }
        }
        if (opciones.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay reservas pendientes de confirmación.");
            return;
        }
        String seleccion = (String) JOptionPane.showInputDialog(this, "Seleccione la reserva a confirmar:",
                "Confirmar reserva", JOptionPane.QUESTION_MESSAGE, null, opciones.toArray(), opciones.get(0));
        if (seleccion == null) return;
        int idx = opciones.indexOf(seleccion);
        int indiceReserva = indices.get(idx);
        boolean ok = sistema.confirmarReserva(indiceReserva);
        if (ok) {
            escribir("Reserva confirmada: " + reservas[indiceReserva]);
            JOptionPane.showMessageDialog(this, "Reserva confirmada exitosamente.");
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo confirmar la reserva.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarEstadisticas() {
        escribir("--- ESTADÍSTICAS DEL SISTEMA ---\n" + sistema.generarEstadisticas());
    }

    private void salir() {
        dispose();
    }

    private String input(String mensaje) {
        return JOptionPane.showInputDialog(this, mensaje);
    }
}