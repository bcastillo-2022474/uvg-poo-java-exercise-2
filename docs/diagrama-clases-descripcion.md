# Diagrama de Clases UML - Sistema de Reservas de Salones

## Descripción del Diagrama

El diagrama de clases sigue el patrón **Modelo-Vista-Controlador (MVC)** con las siguientes relaciones:

### Capa Modelo
```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│     Salon       │    │     Evento      │    │    Reserva      │    │  ListaEspera    │
├─────────────────┤    ├─────────────────┤    ├─────────────────┤    ├─────────────────┤
│ -numero: int    │    │ -encargado: str │    │ -evento: Evento │◆───│ -eventos: []    │
│ -tipo: TipoSalon│    │ -nombre: string │    │ -salon: Salon   │    │ -cantidad: int  │
│ -capacidad: int │    │ -tipo: TipoEvento│   │ -fechaReserva   │    ├─────────────────┤
│ -costoHora: dbl │    │ -fecha: string  │    │ -costoTotal: dbl│    │ +agregarEvento()│
│ -disponible: bol│    │ -horaInicio: str│    │ -confirmada: bol│    │ +removerEvento()│
├─────────────────┤    │ -horaFin: string│    ├─────────────────┤    │ +obtenerSiguiente()│
│ +constructor()  │    │ -cantidadPers:int│   │ +constructor()  │    │ +estaVacia()    │
│ +getters/setters│    │ -depositoPagado │    │ +calcularCosto()│    │ +mostrarLista() │
│ +esDisponible() │    ├─────────────────┤    │ +confirmar()    │    └─────────────────┘
│ +toString()     │    │ +constructor()  │    │ +toString()     │
└─────────────────┘    │ +getters/setters│    └─────────────────┘
                       │ +calcularDuracion()│
                       │ +esVIP()        │
                       │ +toString()     │
                       └─────────────────┘
```

### Capa Controlador
```
┌─────────────────────────────────────────────┐
│            SistemaReservas                  │
├─────────────────────────────────────────────┤
│ -salones: Salon[]                          │◆──┐
│ -reservas: Reserva[]                       │◆──┤  
│ -listaEspera: ListaEspera                  │◆──┤
│ -contadorReservas: int                     │   │
├─────────────────────────────────────────────┤   │
│ +inicializarSalones()                      │   │
│ +procesarSolicitud(evento): boolean        │   │
│ +asignarSalon(evento): Salon              │   │
│ +validarReglas(evento, salon): boolean     │   │
│ +buscarSalonDisponible(evento): Salon     │   │
│ +liberarSalon(numeroSalon): void          │   │
│ +generarEstadisticas(): string            │   │
│ +procesarListaEspera(): void              │   │
│ +getSalones(): Salon[]                    │   │
│ +getReservas(): Reserva[]                 │   │
└─────────────────────────────────────────────┘   │
                    ▲                             │
                    │ usa                         │
                    │                             ▼
┌─────────────────────────────────────────────┐   Composición
│                Principal                    │   (1 a muchos)
├─────────────────────────────────────────────┤
│ -sistema: SistemaReservas                  │◆──┘
│ -scanner: Scanner                          │
├─────────────────────────────────────────────┤
│ +main(args: String[]): void                │
│ +mostrarMenu(): void                       │
│ +registrarSalones(): void                  │
│ +ingresarSolicitud(): void                 │
│ +procesarAsignacion(): void                │
│ +consultarDisponibilidad(): void           │
│ +mostrarListaEspera(): void                │
│ +mostrarEstadisticas(): void               │
│ +salir(): void                             │
└─────────────────────────────────────────────┘
```

### Capa Vista (Solo interacción con usuario)

## Enums Utilizados

```java
enum TipoSalon { PEQUEÑO, MEDIANO, GRANDE }
enum TipoEvento { NORMAL, VIP }
```

## Relaciones Principales

1. **SistemaReservas** tiene composición con:
   - Array de **Salon** (1 a muchos)
   - Array de **Reserva** (1 a muchos)  
   - **ListaEspera** (1 a 1)

2. **Reserva** tiene asociación con:
   - **Evento** (1 a 1)
   - **Salon** (1 a 1)

3. **ListaEspera** contiene:
   - Array de **Evento** (1 a muchos)

4. **Principal** usa **SistemaReservas** (dependencia)

## Cumplimiento del Patrón MVC

- **Modelo**: `Salon`, `Evento`, `Reserva`, `ListaEspera` - Contienen datos y lógica básica
- **Vista**: `Principal` - Única clase que interactúa con el usuario (System.out.println)
- **Controlador**: `SistemaReservas` - Contiene lógica de negocio y coordina modelos

Esta arquitectura asegura separación de responsabilidades y facilita el mantenimiento del código.