/*
 * Programador: Joao
 * Descripción: Clase que representa un evento que solicita reserva de salón
 * Fecha de creación: 25/08/2025
 * Fecha de última modificación: 25/08/2025
 */
package modelo;

public class Evento {
    private String encargado;
    private String nombre;
    private TipoEvento tipo;
    private String fecha;
    private String horaInicio;
    private String horaFin;
    private int cantidadPersonas;
    private boolean depositoPagado;
    
    public Evento(String encargado, String nombre, TipoEvento tipo, String fecha, 
                  String horaInicio, String horaFin, int cantidadPersonas) {
        this.encargado = encargado;
        this.nombre = nombre;
        this.tipo = tipo;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.cantidadPersonas = cantidadPersonas;
        this.depositoPagado = false;
    }
    
    public String getEncargado() {
        return encargado;
    }
    
    public void setEncargado(String encargado) {
        this.encargado = encargado;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public TipoEvento getTipo() {
        return tipo;
    }
    
    public void setTipo(TipoEvento tipo) {
        this.tipo = tipo;
    }
    
    public String getFecha() {
        return fecha;
    }
    
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    
    public String getHoraInicio() {
        return horaInicio;
    }
    
    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }
    
    public String getHoraFin() {
        return horaFin;
    }
    
    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }
    
    public int getCantidadPersonas() {
        return cantidadPersonas;
    }
    
    public void setCantidadPersonas(int cantidadPersonas) {
        this.cantidadPersonas = cantidadPersonas;
    }
    
    public boolean isDepositoPagado() {
        return depositoPagado;
    }
    
    public void setDepositoPagado(boolean depositoPagado) {
        this.depositoPagado = depositoPagado;
    }
    
    public int calcularDuracion() {
        int inicio = Integer.parseInt(horaInicio.replace(":", ""));
        int fin = Integer.parseInt(horaFin.replace(":", ""));
        
        if (fin <= inicio) {
            fin += 2400;
        }
        
        int minutosDuracion = ((fin / 100) * 60 + (fin % 100)) - ((inicio / 100) * 60 + (inicio % 100));
        return (int) Math.ceil(minutosDuracion / 60.0);
    }
    
    public boolean esVIP() {
        return this.tipo == TipoEvento.VIP;
    }
    
    @Override
    public String toString() {
        return String.format("Evento: %s - Encargado: %s - Tipo: %s - Fecha: %s - Horario: %s a %s - Personas: %d - Depósito: %s",
                nombre, encargado, tipo.getDescripcion(), fecha, horaInicio, horaFin, cantidadPersonas,
                depositoPagado ? "Pagado" : "Pendiente");
    }
}