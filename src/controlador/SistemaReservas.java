/*
 * Programador: Joao
 * Descripción: Controlador principal que maneja la lógica de negocio del sistema de reservas
 * Fecha de creación: 25/08/2025
 * Fecha de última modificación: 25/08/2025
 */
package controlador;

import modelo.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class SistemaReservas {
    private Salon[] salones;
    private Reserva[] reservas;
    private ListaEspera listaEspera;
    private int cantidadSalones;
    private int cantidadReservas;
    private int contadorReservas;
    private static final int CAPACIDAD_SALONES = 20;
    private static final int CAPACIDAD_RESERVAS = 100;
    
    public SistemaReservas() {
        this.salones = new Salon[CAPACIDAD_SALONES];
        this.reservas = new Reserva[CAPACIDAD_RESERVAS];
        this.listaEspera = new ListaEspera();
        this.cantidadSalones = 0;
        this.cantidadReservas = 0;
        this.contadorReservas = 1;
        inicializarSalones();
    }
    
    public void inicializarSalones() {
        salones[0] = new Salon(101, TipoSalon.PEQUEÑO, 25, 50.0);
        salones[1] = new Salon(102, TipoSalon.PEQUEÑO, 30, 55.0);
        salones[2] = new Salon(201, TipoSalon.MEDIANO, 60, 80.0);
        salones[3] = new Salon(202, TipoSalon.MEDIANO, 70, 85.0);
        salones[4] = new Salon(301, TipoSalon.GRANDE, 150, 120.0);
        cantidadSalones = 5;
    }
    
    public boolean agregarSalon(Salon salon) {
        if (cantidadSalones < CAPACIDAD_SALONES) {
            salones[cantidadSalones] = salon;
            cantidadSalones++;
            return true;
        }
        return false;
    }
    
    public String procesarSolicitud(Evento evento) {
        if (!validarReglas(evento, null)) {
            return "Solicitud rechazada: No cumple con las reglas del centro de eventos.";
        }
        
        Salon salonAsignado = buscarSalonDisponible(evento);
        
        if (salonAsignado != null && validarReglas(evento, salonAsignado)) {
            Reserva nuevaReserva = new Reserva(evento, salonAsignado);
            reservas[cantidadReservas] = nuevaReserva;
            cantidadReservas++;
            contadorReservas++;
            
            return String.format("Solicitud procesada exitosamente. Salón #%d asignado. Costo: $%.2f",
                    salonAsignado.getNumero(), nuevaReserva.getCostoTotal());
        } else {
            listaEspera.agregarEvento(evento);
            return "No hay salones disponibles. Evento agregado a lista de espera.";
        }
    }
    
    public Salon buscarSalonDisponible(Evento evento) {
        for (int i = 0; i < cantidadSalones; i++) {
            Salon salon = salones[i];
            
            if (salon.isDisponible() && 
                salon.getCapacidad() >= evento.getCantidadPersonas() &&
                cumpleRestriccionTipo(evento, salon)) {
                
                if (!hayConflictoHorario(evento, salon)) {
                    return salon;
                }
            }
        }
        return null;
    }
    
    private boolean cumpleRestriccionTipo(Evento evento, Salon salon) {
        if (evento.esVIP()) {
            return salon.getTipo() == TipoSalon.GRANDE;
        }
        return true;
    }
    
    private boolean hayConflictoHorario(Evento eventoNuevo, Salon salon) {
        for (int i = 0; i < cantidadReservas; i++) {
            Reserva reserva = reservas[i];
            
            if (reserva.getSalon().getNumero() == salon.getNumero() && 
                reserva.getEvento().getFecha().equals(eventoNuevo.getFecha())) {
                
                if (horariosSeSuperponen(eventoNuevo, reserva.getEvento())) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private boolean horariosSeSuperponen(Evento evento1, Evento evento2) {
        int inicio1 = convertirHoraAMinutos(evento1.getHoraInicio());
        int fin1 = convertirHoraAMinutos(evento1.getHoraFin());
        int inicio2 = convertirHoraAMinutos(evento2.getHoraInicio());
        int fin2 = convertirHoraAMinutos(evento2.getHoraFin());
        
        return !(fin1 <= inicio2 || fin2 <= inicio1);
    }
    
    private int convertirHoraAMinutos(String hora) {
        String[] partes = hora.split(":");
        return Integer.parseInt(partes[0]) * 60 + Integer.parseInt(partes[1]);
    }
    
    public boolean validarReglas(Evento evento, Salon salon) {
        return validarReglaDePago(evento) &&
               validarReglaDeCapacidad(evento, salon) &&
               validarReglaTipoVIP(evento, salon) &&
               validarReglaDisponibilidad(evento, salon) &&
               validarReglaAnticipar(evento);
    }
    
    private boolean validarReglaDePago(Evento evento) {
        return evento.isDepositoPagado();
    }
    
    private boolean validarReglaDeCapacidad(Evento evento, Salon salon) {
        if (salon == null) return true;
        return salon.getCapacidad() >= evento.getCantidadPersonas();
    }
    
    private boolean validarReglaTipoVIP(Evento evento, Salon salon) {
        if (salon == null) return true;
        if (evento.esVIP()) {
            return salon.getTipo() == TipoSalon.GRANDE;
        }
        return true;
    }
    
    private boolean validarReglaDisponibilidad(Evento evento, Salon salon) {
        if (salon == null) return true;
        return !hayConflictoHorario(evento, salon);
    }
    
    private boolean validarReglaAnticipar(Evento evento) {
        try {
            LocalDate fechaEvento = LocalDate.parse(evento.getFecha(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            LocalDate hoy = LocalDate.now();
            return fechaEvento.isAfter(hoy);
        } catch (DateTimeParseException e) {
            return false;
        }
    }
    
    public boolean confirmarReserva(int indiceReserva) {
        if (indiceReserva >= 0 && indiceReserva < cantidadReservas) {
            Reserva reserva = reservas[indiceReserva];
            reserva.confirmarReserva();
            return true;
        }
        return false;
    }
    
    public void liberarSalon(int numeroSalon) {
        for (int i = 0; i < cantidadSalones; i++) {
            if (salones[i].getNumero() == numeroSalon) {
                salones[i].setDisponible(true);
                procesarListaEspera();
                break;
            }
        }
    }
    
    public void procesarListaEspera() {
        if (!listaEspera.estaVacia()) {
            Evento eventoEspera = listaEspera.obtenerSiguiente();
            Salon salonDisponible = buscarSalonDisponible(eventoEspera);
            
            if (salonDisponible != null) {
                listaEspera.removerEvento(0);
                Reserva nuevaReserva = new Reserva(eventoEspera, salonDisponible);
                reservas[cantidadReservas] = nuevaReserva;
                cantidadReservas++;
            }
        }
    }
    
    public String generarEstadisticas() {
        int eventosRealizados = 0;
        double ingresosTotal = 0.0;
        
        for (int i = 0; i < cantidadReservas; i++) {
            if (reservas[i].isConfirmada()) {
                eventosRealizados++;
                ingresosTotal += reservas[i].getCostoTotal();
            }
        }
        
        double promedioIngresos = eventosRealizados > 0 ? ingresosTotal / eventosRealizados : 0.0;
        
        StringBuilder estadisticas = new StringBuilder();
        estadisticas.append("=== ESTADÍSTICAS DEL SISTEMA ===\n");
        estadisticas.append("Salones registrados: ").append(cantidadSalones).append("\n");
        estadisticas.append("Reservas totales: ").append(cantidadReservas).append("\n");
        estadisticas.append("Eventos confirmados: ").append(eventosRealizados).append("\n");
        estadisticas.append("Eventos en espera: ").append(listaEspera.getCantidad()).append("\n");
        estadisticas.append("Ingresos totales: $").append(String.format("%.2f", ingresosTotal)).append("\n");
        estadisticas.append("Promedio por evento: $").append(String.format("%.2f", promedioIngresos)).append("\n");
        
        return estadisticas.toString();
    }
    
    public Salon[] getSalones() {
        Salon[] salonesActivos = new Salon[cantidadSalones];
        for (int i = 0; i < cantidadSalones; i++) {
            salonesActivos[i] = salones[i];
        }
        return salonesActivos;
    }
    
    public Reserva[] getReservas() {
        Reserva[] reservasActivas = new Reserva[cantidadReservas];
        for (int i = 0; i < cantidadReservas; i++) {
            reservasActivas[i] = reservas[i];
        }
        return reservasActivas;
    }
    
    public ListaEspera getListaEspera() {
        return listaEspera;
    }
    
    public int getCantidadSalones() {
        return cantidadSalones;
    }
    
    public int getCantidadReservas() {
        return cantidadReservas;
    }
}