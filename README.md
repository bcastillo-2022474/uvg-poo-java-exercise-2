# Sistema de Reservas de Salones

Sistema de gestión para reservas de salones en centro de eventos con interfaz gráfica Swing.

## Ejecución

```bash
# Compilar
javac -d out -cp src src/vista/Principal.java src/modelo/*.java src/controlador/*.java

# Ejecutar
java -cp out vista.Principal
```

## Funcionalidades

- Registro de salones (Pequeño/Mediano/Grande)
- Solicitudes de eventos (Normal/VIP) 
- Asignación automática con reglas de negocio
- Lista de espera para eventos sin salón
- Estadísticas de ingresos y eventos
- Interfaz gráfica intuitiva

## Arquitectura

**MVC Pattern:**
- **Modelo:** Salon, Evento, Reserva, ListaEspera
- **Vista:** Principal (Swing GUI)
- **Controlador:** SistemaReservas

## Reglas de Negocio

1. Depósito pagado requerido
2. Capacidad del salón suficiente
3. Eventos VIP solo en salones grandes
4. Sin conflictos de horario
5. Reserva con 24h anticipación