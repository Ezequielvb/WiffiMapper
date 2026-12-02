# 📶 WiffiMapper

**App Android para medir la cobertura WiFi de un espacio y convertirla en un mapa de calor sobre su plano.**

Pensada para técnicos que instalan o revisan redes WiFi (oficinas, hoteles, viviendas): subes el plano, recorres el espacio tocando en el plano dónde estás y la app registra la intensidad de la señal en cada punto. El resultado es un mapa que muestra de un vistazo las **zonas sin cobertura** y dónde conviene colocar un repetidor o punto de acceso.

> 🚧 **Proyecto en desarrollo.** El escaneo de señal y el modelo de datos están hechos. El mapa de calor sobre el plano es la siguiente fase (ver [hoja de ruta](#️-hoja-de-ruta)).

![Kotlin](https://img.shields.io/badge/Kotlin-2.0-7F52FF?style=flat&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?style=flat&logo=jetpackcompose&logoColor=white)
![Hilt](https://img.shields.io/badge/Hilt-DI-34A853?style=flat&logo=android&logoColor=white)
![Room](https://img.shields.io/badge/Room-SQLite-003B57?style=flat&logo=sqlite&logoColor=white)
![minSdk](https://img.shields.io/badge/minSdk-26-lightgrey?style=flat)

---

## ✨ Funcionalidades

### Ya disponible
- **Escaneo rápido de la red conectada**: intensidad de la señal (RSSI) en **dBm**, porcentaje y nombre de la red (SSID).
- **Clasificación de la calidad de la señal** con código de colores:

  | Calidad | Rango | Color |
  |---|---|---|
  | Excelente | ≥ −50 dBm | 🟢 |
  | Buena | −50 a −70 dBm | 🟡 |
  | Regular | −70 a −80 dBm | 🟠 |
  | Débil | < −80 dBm | 🔴 |

- **Monitorización continua** de la señal (cada segundo) mediante corrutinas y `StateFlow`.
- **Gestión de permisos** de WiFi y ubicación en tiempo de ejecución (Android exige la ubicación para leer datos de redes WiFi).

### Modelo de datos
La base de datos local (Room) ya está preparada para el flujo completo:

```
Usuario ─┬─< Proyecto ─┬─< Plano ─┬─< Punto de señal
         │             │          │   (x, y, dBm, SSID, fecha)
```

- Un **usuario** tiene varios **proyectos** (por ejemplo, "Hotel Centro").
- Cada proyecto tiene varios **planos** (planta baja, primera planta…), guardados como imagen.
- En cada plano se registran **puntos de señal** con su posición (x, y), intensidad en dBm, red y fecha.
- Borrado en cascada y relaciones `ProjectWithPlans` / `PlanWithPoints` para cargar todo de una vez.

## 🏗️ Arquitectura

Arquitectura por capas con **MVVM** e inyección de dependencias con **Hilt**:

```
ui/            → Pantallas Compose + ViewModels (StateFlow)
domain/model/  → Modelos de dominio (Project, SignalPoint)
data/
 ├─ service/   → WifiService: lectura de la señal con WifiManager
 ├─ local/     → Room: entidades, DAOs, relaciones y LocalDataSource
 └─ mapper/    → Conversión entidad ↔ modelo de dominio
di/            → Módulo de Hilt
util/          → Constantes y gestión de permisos
```

## 🛠️ Tecnologías

| Área | Tecnología |
|---|---|
| Lenguaje | Kotlin 2.0 |
| Interfaz | Jetpack Compose + Material 3 |
| Arquitectura | MVVM, StateFlow, corrutinas |
| Inyección de dependencias | Hilt |
| Persistencia | Room (SQLite) con KSP |
| Imágenes de planos | Coil |
| Navegación | Navigation Compose |

## 🗺️ Hoja de ruta

- [x] Escaneo de señal WiFi en tiempo real (dBm, %, calidad, SSID)
- [x] Gestión de permisos
- [x] Modelo de datos: usuarios, proyectos, planos y puntos de señal
- [ ] Panel de proyectos (crear, listar y borrar)
- [ ] Subir la imagen del plano desde la galería
- [ ] Tocar sobre el plano para registrar un punto de medición
- [ ] **Mapa de calor** interpolando los puntos medidos
- [ ] Exportar el informe de cobertura (PDF / imagen)
- [ ] Guardar las contraseñas de usuario con hash (no en texto plano)

## 🚀 Cómo ejecutarlo

1. Clona el repositorio:
   ```bash
   git clone https://github.com/Ezequielvb/WiffiMapper.git
   ```
2. Ábrelo con **Android Studio** (Ladybug o superior).
3. Ejecútalo en un **móvil físico** con Android 8.0 (API 26) o superior. En el emulador la señal WiFi es simulada.
4. Acepta los permisos de **WiFi y ubicación**.

## 👤 Autor

**Ezequiel Vargas Berrocal**: desarrollador DAM especializándose en ciberseguridad.
[GitHub](https://github.com/Ezequielvb) · [LinkedIn](https://www.linkedin.com/in/ezequiel-vargas-berrocal-5124b1258/)
