# Análisis del Sistema de Reservas de Salones

## Requisitos Funcionales

1. **Gestión de Salones**: El sistema debe permitir registrar al menos 4 salones con diferentes tipos (Pequeño, Mediano, Grande)
2. **Recepción de Solicitudes**: Debe recibir solicitudes de reserva con datos del evento (encargado, nombre, tipo, fecha, horario)
3. **Asignación de Salones**: Debe asignar salones verificando reglas de negocio establecidas
4. **Lista de Espera**: Debe mantener una lista de espera para eventos que no pueden ser asignados inmediatamente
5. **Validación de Restricciones**: Los salones grandes solo para eventos VIP
6. **Verificación de Disponibilidad**: Debe verificar disponibilidad por fecha y horario
7. **Aplicación de Reglas de Negocio**: Al menos 3 reglas de validación para asignación
8. **Gestión de Estadísticas**: Mostrar información de eventos realizados mensualmente y ingresos (puntos extra)

## Clases Identificadas

### Clase Salon (Modelo)
**Propósito**: Representa un salón del centro de eventos con sus características físicas y de costo.

**Atributos**:
- `numero`: Identificador único del salón para diferenciarlo de otros salones
- `tipo`: Tipo de salón (PEQUEÑO, MEDIANO, GRANDE) que determina las restricciones de uso
- `capacidad`: Capacidad máxima de personas que pueden ocupar el salón simultáneamente
- `costoHora`: Costo de alquiler por hora en moneda local para calcular precios
- `disponible`: Estado de disponibilidad del salón para nuevas reservas

**Métodos**:
- Constructor: Inicializar salón con todas sus características básicas
- `getters/setters`: Proporcionar acceso controlado a todos los atributos privados
- `esDisponible()`: Verificar si el salón está disponible para reserva
- `toString()`: Generar representación textual completa del salón

### Clase Evento (Modelo)  
**Propósito**: Representa un evento que solicita reserva de salón con toda su información relevante.

**Atributos**:
- `encargado`: Nombre del responsable del evento para contacto y responsabilidad
- `nombre`: Nombre descriptivo del evento para identificación
- `tipo`: Tipo de evento (NORMAL, VIP) que determina restricciones de salón
- `fecha`: Fecha específica del evento para verificar disponibilidad
- `horaInicio`: Hora de inicio del evento para calcular duración y conflictos
- `horaFin`: Hora de finalización del evento para liberar el salón
- `cantidadPersonas`: Número de asistentes esperados para validar capacidad del salón
- `depositoPagado`: Estado del pago del depósito requerido para confirmar reserva

**Métodos**:
- Constructor: Crear evento con todos los datos básicos necesarios
- `getters/setters`: Proporcionar acceso controlado a propiedades del evento
- `calcularDuracion()`: Calcular duración total en horas para costos
- `esVIP()`: Verificar si el evento requiere salón grande
- `toString()`: Mostrar información completa del evento

### Clase Reserva (Modelo)
**Propósito**: Representa la asignación exitosa de un salón a un evento específico con todos los detalles financieros.

**Atributos**:
- `evento`: Referencia al evento que fue reservado exitosamente
- `salon`: Referencia al salón asignado al evento
- `fechaReserva`: Fecha cuando se realizó la reserva para auditoría
- `costoTotal`: Costo total calculado basado en duración y tarifa por hora
- `confirmada`: Estado de confirmación de la reserva tras cumplir reglas

**Métodos**:
- Constructor: Crear reserva vinculando evento con salón asignado
- `calcularCosto()`: Calcular costo total multiplicando duración por tarifa
- `confirmarReserva()`: Marcar reserva como confirmada tras validaciones
- `toString()`: Mostrar detalles completos de la reserva

### Clase ListaEspera (Modelo)
**Propósito**: Gestionar eventos que no pudieron ser asignados inmediatamente y esperan disponibilidad.

**Atributos**:
- `eventos`: Arreglo dinámico de eventos que esperan asignación de salón
- `cantidad`: Número actual de eventos en espera para control de límites

**Métodos**:
- `agregarEvento()`: Añadir nuevo evento al final de la lista de espera
- `removerEvento()`: Quitar evento específico cuando se asigna salón
- `obtenerSiguiente()`: Obtener próximo evento en espera siguiendo orden FIFO
- `estaVacia()`: Verificar si no hay eventos esperando
- `mostrarLista()`: Presentar todos los eventos en espera

### Clase SistemaReservas (Controlador)
**Propósito**: Controlar toda la lógica de negocio y coordinar operaciones entre los diferentes modelos del sistema.

**Atributos**:
- `salones`: Arreglo de todos los salones disponibles en el centro de eventos
- `reservas`: Arreglo de todas las reservas activas y confirmadas
- `listaEspera`: Instancia única de lista de espera para eventos pendientes
- `contadorReservas`: Contador para generar IDs únicos de reservas

**Métodos**:
- `inicializarSalones()`: Configurar salones iniciales del sistema (mínimo 4)
- `procesarSolicitud()`: Procesar nueva solicitud verificando disponibilidad y reglas
- `asignarSalon()`: Asignar salón apropiado según tipo de evento y reglas
- `validarReglas()`: Aplicar las 5 reglas de validación antes de confirmar
- `buscarSalonDisponible()`: Encontrar salón que cumpla requisitos del evento
- `liberarSalon()`: Marcar salón como disponible tras finalizar evento
- `generarEstadisticas()`: Calcular ingresos mensuales y eventos realizados
- `procesarListaEspera()`: Intentar asignar salones a eventos en espera

### Clase Principal (Vista)
**Propósito**: Proporcionar interfaz de usuario para interactuar con todas las funcionalidades del sistema.

**Atributos**:
- `sistema`: Referencia al controlador para ejecutar operaciones
- `scanner`: Objeto Scanner para capturar entrada de datos del usuario

**Métodos**:
- `main()`: Punto de entrada principal del programa
- `mostrarMenu()`: Presentar todas las opciones disponibles al usuario
- `registrarSalones()`: Interfaz para que usuario registre salones iniciales
- `ingresarSolicitud()`: Capturar datos completos de nueva solicitud de evento
- `procesarAsignacion()`: Mostrar proceso de asignación y resultado
- `consultarDisponibilidad()`: Mostrar salones disponibles por fecha
- `mostrarListaEspera()`: Presentar eventos que esperan asignación
- `mostrarEstadisticas()`: Presentar reportes de ingresos y eventos mensuales
- `salir()`: Cerrar programa de manera controlada

## Reglas de Negocio (Mínimo 5)

1. **Regla de Depósito**: Todo evento debe tener el depósito pagado antes de confirmar la reserva final
2. **Regla de Capacidad**: El salón asignado debe tener capacidad suficiente para el número de personas del evento
3. **Regla de Tipo VIP**: Solo los salones grandes pueden ser asignados a eventos de tipo VIP
4. **Regla de Disponibilidad**: No puede haber conflictos de horario en el mismo salón para la misma fecha
5. **Regla de Anticipación**: Las reservas deben realizarse con al menos 24 horas de anticipación a la fecha del evento

## Patrón MVC Aplicado

- **Modelo**: Clases Salon, Evento, Reserva, ListaEspera (datos y lógica básica)
- **Vista**: Clase Principal (interacción con usuario, único lugar con System.out.println)
- **Controlador**: Clase SistemaReservas (lógica de negocio y coordinación entre modelos)