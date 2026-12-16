# PlanEscapadas

Proyecto base del examen práctico de Android (2.º DAM · PMDM).

## Requisitos

- Android Studio Ladybug (o superior)
- JDK 17
- Emulador o dispositivo con API 24+

## Cómo abrir el proyecto

1. Descomprime el ZIP del examen.
2. En Android Studio: **File → Open** y selecciona la carpeta `PlanEscapadas`.
3. Espera a que Gradle sincronice (puede tardar la primera vez).
4. Ejecuta el módulo **app**.

## Qué incluye el proyecto base

La aplicación ya arranca y permite moverse entre pantallas. Hay implementaciones provisionales marcadas con comentarios `TODO EXAMEN` que debes completar:

| Apartado | Archivo | Qué hacer |
|----------|---------|-----------|
| A1–A2 | `LogicaPlanes.kt` | Validación y filtrado |
| B1 | `PlanAdapter.kt` | Carga de imagen con Glide |
| B2 | `Navegacion.kt` | Enviar ciudad por Intent |
| B3 | `DetalleActivity.kt` | Leer ciudad del Intent |
| C1–C2 | `PlanDao.kt` | Consultas Room filtradas por usuario |
| D1 | `CatalogoRepository.kt` | Mapear DTO → Plan |
| D2 | `CatalogoViewModel.kt` | Estados de carga y error |
| E1–E3 | `ComunidadRepository.kt` | Auth, escritura y listener Firestore |
| F1–F2 | `ComunidadRepository.kt` | ID de conversación y subida de foto |
| F3 | `firestore.rules` | Regla de borrado |

## Datos de prueba

- Usuario local: `demo` (hardcodeado en `MainActivity`).
- Catálogo: servicio simulado en `CatalogoApi.kt` (busca `error` para forzar fallo, o `Ronda` para filtrar).
- Firebase / Cloudinary: no hace falta configurar cuentas; los apartados E y F se evalúan por código.

## Estructura relevante

```
app/src/main/java/com/example/planescapadas/
├── MainActivity.kt          # Lista local + formularios
├── CatalogoActivity.kt      # Catálogo remoto (Retrofit)
├── DetalleActivity.kt       # Detalle de un plan
├── PlanAdapter.kt           # RecyclerView
├── LogicaPlanes.kt          # Validación y filtrado (A)
├── PlanDao.kt / AppDatabase # Room (C)
├── CatalogoRepository.kt    # Retrofit (D)
├── CatalogoViewModel.kt     # ViewModel (D)
└── ComunidadRepository.kt   # Firebase (E/F)
```

## Notas

- No cambies dependencias, esquema de Room ni nombres de clases salvo para corregir un error.
- Entrega un ZIP del proyecto **sin** carpetas `build/` ni `.gradle/`.
