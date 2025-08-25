# Diagrama de Clases UML - Sistema de Reservas de Salones

## Descripción del Diagrama

El diagrama de clases implementa el patrón **Modelo-Vista-Controlador (MVC)** con interfaz gráfica Swing.

## Clases del Sistema

### **Enumeraciones**
```
┌─────────────────┐    ┌─────────────────┐
│   TipoSalon     │    │   TipoEvento    │
├─────────────────┤    ├─────────────────┤
│ PEQUEÑO         │    │ NORMAL          │
│ MEDIANO         │    │ VIP             │
│ GRANDE          │    └─────────────────┘
│ -descripcion    │
│ -nivel          │
└─────────────────┘
```

### **Capa Modelo**
```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│     Salon       │    │     Evento      │    │    Reserva      │
├─────────────────┤    ├─────────────────┤    ├─────────────────┤
│ -numero: int    │    │ -encargado      │    │ -evento ────────┼──┐
│ -tipo ──────────┼──┐ │ -nombre         │    │ -salon ─────────┼─┐│
│ -capacidad: int │  │ │ -tipo ──────────┼──┐ │ -fechaReserva   │ ││
│ -costoHora      │  │ │ -fecha          │  │ │ -costoTotal     │ ││
│ -disponible     │  │ │ -horaInicio     │  │ │ -confirmada     │ ││
├─────────────────┤  │ │ -horaFin        │  │ ├─────────────────┤ ││
│ +esDisponible() │  │ │ -cantidadPers   │  │ │ +calcularCosto()│ ││
│ +toString()     │  │ │ -depositoPagado │  │ │ +confirmar()    │ ││
└─────────────────┘  │ ├─────────────────┤  │ │ +toString()     │ ││
                     │ │ +calcularDur()  │  │ └─────────────────┘ ││
                     │ │ +esVIP()        │  │                     ││
                     │ │ +toString()     │  │ ┌─────────────────┐ ││
                     │ └─────────────────┘  │ │  ListaEspera    │ ││
                     │                      │ ├─────────────────┤ ││
                     │                      │ │ -eventos[] ─────┼─┘│
                     │                      │ │ -cantidad: int  │  │
                     │                      │ ├─────────────────┤  │
                     │                      │ │ +agregar()      │  │
                     │                      │ │ +remover()      │  │
                     │                      │ │ +obtenerSig()   │  │
                     │                      │ │ +estaVacia()    │  │
                     │                      │ │ +mostrarLista() │  │
                     │                      │ └─────────────────┘  │
                     │                      └──────────────────────┘
                     └─────────────────────────────────────────────┘
```

### **Capa Controlador**
```
┌─────────────────────────────────────────────────────────────┐
│                    SistemaReservas                          │
├─────────────────────────────────────────────────────────────┤
│ -salones: Salon[]              ◆─── Composición            │
│ -reservas: Reserva[]           ◆─── (1 a muchos)           │
│ -listaEspera: ListaEspera      ◆─── (1 a 1)                │
│ -cantidadSalones: int                                       │
│ -cantidadReservas: int                                      │
├─────────────────────────────────────────────────────────────┤
│ +inicializarSalones(): void                                 │
│ +procesarSolicitud(Evento): String                         │
│ +buscarSalonDisponible(Evento): Salon                      │
│ +validarReglas(Evento, Salon): boolean                     │
│ +confirmarReserva(int): boolean                            │
│ +liberarSalon(int): void                                   │
│ +procesarListaEspera(): void                               │
│ +generarEstadisticas(): String                             │
│ +agregarSalon(Salon): boolean                              │
│ -validarReglaDePago(Evento): boolean                       │
│ -validarReglaDeCapacidad(Evento, Salon): boolean          │
│ -validarReglaTipoVIP(Evento, Salon): boolean              │
│ -validarReglaDisponibilidad(Evento, Salon): boolean       │
│ -validarReglaAnticipar(Evento): boolean                    │
│ -hayConflictoHorario(Evento, Salon): boolean               │
│ -horariosSeSuperponen(Evento, Evento): boolean            │
└─────────────────────────────────────────────────────────────┘
```

### **Capa Vista (Interfaz Gráfica Swing)**
```
┌─────────────────────────────────────────────────────────────┐
│                    Principal (JFrame)                      │
├─────────────────────────────────────────────────────────────┤
│ -sistema: SistemaReservas      ◆─── Usa (Dependencia)      │
│ -salida: JTextArea                                          │
├─────────────────────────────────────────────────────────────┤
│ +main(String[]): void                                       │
│ -inicializarUI(): void                                      │
│ -crearBoton(String, Runnable): JButton                     │
│ -escribir(String): void                                     │
│ -registrarSalon(): void                                     │
│ -ingresarSolicitud(): void                                  │
│ -consultarDisponibilidad(): void                            │
│ -mostrarReservas(): void                                    │
│ -mostrarListaEspera(): void                                 │
│ -confirmarReserva(): void                                   │
│ -mostrarEstadisticas(): void                                │
│ -salir(): void                                              │
│ -input(String): String                                      │
└─────────────────────────────────────────────────────────────┘
```

## Relaciones Principales

### **Composición (◆)**
- **SistemaReservas** ◆─── **Salon[]** (1 a muchos)
- **SistemaReservas** ◆─── **Reserva[]** (1 a muchos)
- **SistemaReservas** ◆─── **ListaEspera** (1 a 1)
- **Reserva** ◆─── **Evento** (1 a 1)
- **Reserva** ◆─── **Salon** (1 a 1)
- **ListaEspera** ◆─── **Evento[]** (1 a muchos)
- **Principal** ◆─── **SistemaReservas** (1 a 1)

### **Asociación**
- **Salon** ──── **TipoSalon**
- **Evento** ──── **TipoEvento**

### **Dependencia (Creación)**
- **SistemaReservas** ╌╌► **Salon** (create)
- **SistemaReservas** ╌╌► **Reserva** (create)
- **SistemaReservas** ╌╌► **ListaEspera** (create)
- **Principal** ╌╌► **Evento** (create)
- **Principal** ╌╌► **Salon** (create)

## Implementación del Patrón MVC

### **Modelo** (Datos y Lógica de Dominio)
- `Salon`, `Evento`, `Reserva`, `ListaEspera`
- `TipoSalon`, `TipoEvento` (Enumeraciones)
- Contienen atributos, validaciones básicas y reglas de negocio simples

### **Vista** (Interfaz de Usuario)
- `Principal` - Interfaz gráfica Swing con JFrame
- Única clase que maneja interacción con usuario
- Botones, diálogos de entrada y área de texto para salida
- **No contiene lógica de negocio**

### **Controlador** (Lógica de Negocio)
- `SistemaReservas` - Coordina todas las operaciones
- Implementa las 5 reglas de validación
- Gestiona arrays de objetos (salones, reservas)
- Procesa solicitudes y maneja lista de espera

## Ventajas de esta Arquitectura

1. **Separación de Responsabilidades**: Cada capa tiene un propósito específico
2. **Mantenibilidad**: Cambios en UI no afectan lógica de negocio
3. **Reusabilidad**: Controlador puede usar diferentes interfaces
4. **Testabilidad**: Cada capa se puede probar independientemente
5. **Escalabilidad**: Fácil agregar nuevas funcionalidades

Esta implementación cumple completamente con los requisitos del patrón MVC y las mejores prácticas de programación orientada a objetos.