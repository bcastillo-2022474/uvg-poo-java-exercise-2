/*
 * Programador: Joao
 * Descripción: Clase que representa un salón del centro de eventos con sus características
 * Fecha de creación: 25/08/2025
 * Fecha de última modificación: 25/08/2025
 */
package modelo;

public class Salon {
    private int numero;
    private TipoSalon tipo;
    private int capacidad;
    private double costoHora;
    private boolean disponible;
    
    public Salon(int numero, TipoSalon tipo, int capacidad, double costoHora) {
        this.numero = numero;
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.costoHora = costoHora;
        this.disponible = true;
    }
    
    public int getNumero() {
        return numero;
    }
    
    public void setNumero(int numero) {
        this.numero = numero;
    }
    
    public TipoSalon getTipo() {
        return tipo;
    }
    
    public void setTipo(TipoSalon tipo) {
        this.tipo = tipo;
    }
    
    public int getCapacidad() {
        return capacidad;
    }
    
    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    
    public double getCostoHora() {
        return costoHora;
    }
    
    public void setCostoHora(double costoHora) {
        this.costoHora = costoHora;
    }
    
    public boolean isDisponible() {
        return disponible;
    }
    
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    
    public boolean esDisponible() {
        return this.disponible;
    }
    
    @Override
    public String toString() {
        return String.format("Salón #%d - Tipo: %s - Capacidad: %d personas - Costo: $%.2f/hora - %s",
                numero, tipo.getDescripcion(), capacidad, costoHora, 
                disponible ? "Disponible" : "Ocupado");
    }
}