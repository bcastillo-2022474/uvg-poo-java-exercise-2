/*
 * Programador: Joao
 * Descripción: Clase que representa la asignación exitosa de un salón a un evento específico
 * Fecha de creación: 25/08/2025
 * Fecha de última modificación: 25/08/2025
 */
package modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Reserva {
    private Evento evento;
    private Salon salon;
    private String fechaReserva;
    private double costoTotal;
    private boolean confirmada;
    
    public Reserva(Evento evento, Salon salon) {
        this.evento = evento;
        this.salon = salon;
        this.fechaReserva = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        this.costoTotal = calcularCosto();
        this.confirmada = false;
    }
    
    public Evento getEvento() {
        return evento;
    }
    
    public void setEvento(Evento evento) {
        this.evento = evento;
    }
    
    public Salon getSalon() {
        return salon;
    }
    
    public void setSalon(Salon salon) {
        this.salon = salon;
    }
    
    public String getFechaReserva() {
        return fechaReserva;
    }
    
    public void setFechaReserva(String fechaReserva) {
        this.fechaReserva = fechaReserva;
    }
    
    public double getCostoTotal() {
        return costoTotal;
    }
    
    public void setCostoTotal(double costoTotal) {
        this.costoTotal = costoTotal;
    }
    
    public boolean isConfirmada() {
        return confirmada;
    }
    
    public void setConfirmada(boolean confirmada) {
        this.confirmada = confirmada;
    }
    
    public double calcularCosto() {
        if (evento != null && salon != null) {
            int duracion = evento.calcularDuracion();
            return duracion * salon.getCostoHora();
        }
        return 0.0;
    }
    
    public void confirmarReserva() {
        this.confirmada = true;
        this.salon.setDisponible(false);
    }
    
    @Override
    public String toString() {
        return String.format("RESERVA - %s - Salón #%d - Fecha reserva: %s - Costo: $%.2f - Estado: %s",
                evento.getNombre(), salon.getNumero(), fechaReserva, costoTotal,
                confirmada ? "Confirmada" : "Pendiente");
    }
}