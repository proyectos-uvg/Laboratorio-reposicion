# Radio Mercedes-Benz Clase A - Simulador

Sistema de simulación de radio para vehículos Mercedes-Benz Clase A implementado en Java con interfaz gráfica Swing.

## Compilación y Ejecución

### Compilar el proyecto

```bash
javac -d bin -sourcepath src src/Main.java
```

### Ejecutar la aplicación

```bash
java -cp bin Main
```

### Alternativamente (compilar y ejecutar en un solo comando)

```bash
javac -d bin -sourcepath src src/Main.java && java -cp bin Main
```

## Características

- **Modo Radio**: Sintonización de emisoras FM/AM con memoria de hasta 50 estaciones
- **Modo Reproducción**: Reproducción de playlists con navegación de canciones
- **Modo Teléfono**: Gestión de llamadas con cambio de modo de audio (Speaker/Auriculares)
- **Modo Productividad**: Planificación de viajes (exclusivo Clase A)
- **Interfaz gráfica completa** con validaciones y mensajes de error
- **Arquitectura polimórfica** usando interfaces para intercambiabilidad

## Estructura del Proyecto

```
src/
├── Main.java                          # Clase principal
├── enums/
│   ├── ModoOperacion.java             # Estados del sistema
│   ├── BandaRadio.java                # FM/AM
│   ├── EstadoTelefono.java            # Estados de conexión
│   └── ModoAudio.java                 # Speaker/Auriculares
├── interfaces/
│   └── IRadioClaseA.java              # Interface principal (polimorfismo)
├── modelos/
│   ├── Radio.java                     # Clase principal que implementa IRadioClaseA
│   ├── ModoRadio.java                 # Gestión de emisoras
│   ├── ModoReproduccion.java          # Gestión de playlists
│   ├── ModoTelefono.java              # Gestión de llamadas
│   ├── ModoProductividad.java         # Gestión de viajes
│   ├── Emisora.java                   # Entidad emisora
│   ├── Cancion.java                   # Entidad canción
│   ├── Playlist.java                  # Colección de canciones
│   ├── Contacto.java                  # Entidad contacto
│   ├── Telefono.java                  # Entidad teléfono
│   └── Viaje.java                     # Entidad viaje
└── vista/
    └── InterfazGrafica.java           # GUI con Swing
```

## Uso del Sistema

### Controles Básicos

1. **ENCENDER**: Enciende el radio (botón verde en la parte inferior)
2. **VOL +/VOL -**: Ajusta el volumen (0-10)
3. **Botones de modo**: Cambian entre Radio, Reproducción, Teléfono y Productividad

### Modo Radio

- **Cambiar Banda**: Alterna entre FM (87.5-108.0 MHz) y AM (530-1610 KHz)
- **Frecuencia +0.5 / -0.5**: Navega por frecuencias
- **Guardar Emisora**: Guarda la frecuencia actual en memoria (máx. 50)
- **Cargar Emisora**: Selecciona y carga una emisora guardada

**Emisoras precargadas:**
- FM: Radio Sonora (88.1), Emisoras Unidas (92.3), Radio Disney (95.5), Atmósfera (98.7), La Mega (102.9)
- AM: Radio Punto (640), Sonora (730), TGW (870)

### Modo Reproducción

- **Seleccionar Playlist**: Elige entre Rock Clásico, Pop Hits o Electrónica
- **◄ Anterior / Siguiente ►**: Navega entre canciones

**Playlists precargadas:**
- Rock Clásico: Queen, Led Zeppelin, Eagles
- Pop Hits: The Weeknd, Dua Lipa, Ed Sheeran
- Electrónica: Alan Walker, David Guetta, Avicii

### Modo Teléfono

- **Conectar Teléfono**: Conecta el teléfono precargado con contactos
- **Llamar**: Inicia llamada con el contacto seleccionado
- **Finalizar Llamada**: Termina la llamada activa
- **Cambiar Audio**: Alterna entre Speaker y Auriculares (solo durante llamada)

**Contactos precargados:**
- María García, Juan Pérez, Ana López, Carlos Rodríguez, Laura Martínez

**⚠️ Restricciones durante llamada:**
- No se puede cambiar de modo
- No se puede apagar el radio
- Solo disponibles: finalizar llamada, cambiar audio, ajustar volumen

### Modo Productividad (Exclusivo Clase A)

- **Planificar Viaje**: Ingresa destino, fecha, hora y notas opcionales
- **Ver Detalles**: Selecciona un viaje de la lista para ver información completa

## Validaciones Implementadas

El sistema incluye validaciones completas con mensajes descriptivos:

- Radio apagado: todos los controles deshabilitados excepto ENCENDER
- Límites de frecuencia: notificación al alcanzar máximo/mínimo
- Memoria llena: alerta al intentar guardar emisora #51
- Teléfono desconectado: bloqueo de funciones telefónicas
- Durante llamada: restricción de cambio de modo y apagado
- Playlist no seleccionada: aviso al intentar navegar canciones
- Campos vacíos en viajes: validación de datos obligatorios

## Polimorfismo e Intercambiabilidad

La clase `InterfazGrafica` recibe el radio a través de la interface `IRadioClaseA`:

```java
public InterfazGrafica(IRadioClaseA radio) {
    this.radio = radio;
    // ...
}
```

Para intercambiar implementaciones, **solo se modifica 1 línea en Main.java:**

```java
// Línea actual:
Radio radio = new Radio();

// Para cambiar a otra implementación:
// OtraClaseRadio radio = new OtraClaseRadio();
```

## Documentación JavaDoc

Todas las clases, métodos y atributos están documentados con JavaDoc completo.

Para generar la documentación HTML:

```bash
javadoc -d docs -sourcepath src -subpackages enums:interfaces:modelos:vista
```

## Requisitos del Sistema

- Java JDK 8 o superior
- Sistema operativo: Windows, macOS o Linux
- Resolución mínima recomendada: 1024x768

## Autor

Implementado siguiendo las especificaciones del Laboratorio 4 de Programación Orientada a Objetos.

## Notas Importantes

- **NO hay bucles infinitos** en el código
- **Todos los System.out.println** están solo en Main (para debugging opcional)
- **Separación de responsabilidades**: cada clase tiene una única responsabilidad
- **100% coincidencia con UML** proporcionado
- **Datos precargados** para facilitar pruebas
- **Código compilable** sin errores ni warnings
