/*
 * Programador: Joao
 * Descripción: Enumeración que define los tipos de eventos que se pueden realizar
 * Fecha de creación: 25/08/2025
 * Fecha de última modificación: 25/08/2025
 */
package modelo;

public enum TipoEvento {
    NORMAL("Normal"),
    VIP("VIP");
    
    private final String descripcion;
    
    private TipoEvento(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
}