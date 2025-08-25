/*
 * Programador: Joao
 * Descripción: Enumeración que define los tipos de salones disponibles en el centro de eventos
 * Fecha de creación: 25/08/2025
 * Fecha de última modificación: 25/08/2025
 */
package modelo;

public enum TipoSalon {
    PEQUEÑO("Pequeño", 1),
    MEDIANO("Mediano", 2), 
    GRANDE("Grande", 3);
    
    private final String descripcion;
    private final int nivel;
    
    private TipoSalon(String descripcion, int nivel) {
        this.descripcion = descripcion;
        this.nivel = nivel;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public int getNivel() {
        return nivel;
    }
}