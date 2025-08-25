/*
 * Programador: Joao
 * Descripción: Clase que gestiona eventos que no pudieron ser asignados inmediatamente
 * Fecha de creación: 25/08/2025
 * Fecha de última modificación: 25/08/2025
 */
package modelo;

public class ListaEspera {
    private Evento[] eventos;
    private int cantidad;
    private static final int CAPACIDAD_MAXIMA = 50;
    
    public ListaEspera() {
        this.eventos = new Evento[CAPACIDAD_MAXIMA];
        this.cantidad = 0;
    }
    
    public boolean agregarEvento(Evento evento) {
        if (cantidad < CAPACIDAD_MAXIMA) {
            eventos[cantidad] = evento;
            cantidad++;
            return true;
        }
        return false;
    }
    
    public Evento removerEvento(int indice) {
        if (indice >= 0 && indice < cantidad) {
            Evento eventoRemovido = eventos[indice];
            
            for (int i = indice; i < cantidad - 1; i++) {
                eventos[i] = eventos[i + 1];
            }
            
            eventos[cantidad - 1] = null;
            cantidad--;
            return eventoRemovido;
        }
        return null;
    }
    
    public Evento obtenerSiguiente() {
        if (cantidad > 0) {
            return eventos[0];
        }
        return null;
    }
    
    public boolean estaVacia() {
        return cantidad == 0;
    }
    
    public int getCantidad() {
        return cantidad;
    }
    
    public Evento[] getEventos() {
        Evento[] eventosActivos = new Evento[cantidad];
        for (int i = 0; i < cantidad; i++) {
            eventosActivos[i] = eventos[i];
        }
        return eventosActivos;
    }
    
    public String mostrarLista() {
        if (estaVacia()) {
            return "No hay eventos en lista de espera.";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("LISTA DE ESPERA (").append(cantidad).append(" eventos):\n");
        
        for (int i = 0; i < cantidad; i++) {
            sb.append((i + 1)).append(". ").append(eventos[i].toString()).append("\n");
        }
        
        return sb.toString();
    }
}