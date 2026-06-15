
# 🧠 Guía de Arquitectura del Proyecto: Daniq (Android Nativo)

Este documento define la estructura, responsabilidades y reglas estrictas para mantener una arquitectura limpia, desacoplada y escalable basada en principios de **DDD + Clean Architecture**.

---

# 1. 🧩 Regla de Idioma y Nomenclatura (CRÍTICO)

Se aplica una convención híbrida:

### 🟣 Dominio (Español)

* Entidades de BD (`UsuarioEntity`)
* DAOs (`UsuarioDao`)
* Casos de Uso (`CalcularSaldoMensualUseCase`)
* Variables de estado (`val listaIngresos`)

### 🔵 Infraestructura (Inglés)

* Carpetas (`domain`, `data`, `ui`, `di`)
* Framework (`ViewModel`, `Repository`)

---

# 2. 🏗️ Estructura de Directorios (VERSIÓN PRO)

```text
app/
├── core/                        
│   ├── database/                
│   │   ├── entities/            
│   │   ├── dao/                 
│   │   └── repository/          <-- Interfaces + Implementaciones
│   │
│   ├── di/                      <-- Hilt (OBLIGATORIO)
│   │
│   └── common/                  
│       ├── extensions/          <-- 🔥 Extensiones (Double.aMoneda())
│       ├── formatters/          <-- Moneda, fechas
│       ├── utils/               <-- Helpers puros
│       └── storage/             <-- Manejo de archivos (imágenes)
│
├── features/                    
│   └── {feature}/         
│       ├── ui/                  <-- Screens (SOLO renderizan)
│       ├── components/          <-- Widgets (SOLO UI)
│       ├── viewmodel/           <-- Orquestador
│       ├── domain/              
│       │   ├── usecases/        
│       │   ├── model/           <-- Domain Models (NO UI)
│       │   └── mapper/          <-- 🔥 Transformaciones
│       │
│       └── data/                <-- Repositorios específicos
```

---

# 3. 🔄 Flujo de Datos (OBLIGATORIO)

```text
Database (Entity)
   ↓
DAO
   ↓
Repository
   ↓
UseCase
   ↓
ViewModel (🔥 transforma datos)
   ↓
UI Model
   ↓
UI (Compose)
```

---

# 4. 🧠 Reglas Fundamentales (CRÍTICAS)

---

## 🔥 4.1 UI (Compose)

❌ PROHIBIDO:

* Usar `Entity`
* Usar `DAO`
* Hacer cálculos
* Parsear datos (colores, fechas, etc.)

✅ PERMITIDO:

* Renderizar datos
* Manejar eventos UI

---

## 🔥 4.2 Components

* Deben ser **tontos (dumb components)**
* Reciben **objetos o datos simples**
* No contienen lógica

```kotlin
@Composable
fun BolsilloCard(bolsillo: BolsilloUI)
```

---

## 🔥 4.3 ViewModel (AJUSTE CLAVE)

❌ NO:

* lógica de negocio
* acceso directo a DB

✅ SÍ:

* coordinar UseCases
* manejar estado
* 🔥 **transformar datos a UI Models**

---

## 🔥 4.4 UseCases

* Contienen lógica de negocio
* Son reutilizables entre features

❌ NO:

* lógica de UI
* acceso a Android SDK

---

## 🔥 4.5 Repository

### Regla PRO:

* Deben existir como **interfaces**
* Implementación separada

```kotlin
interface UsuarioRepository {
    fun obtenerUsuario(): Flow<UsuarioEntity?>
}
```

---

## 🔥 4.6 Base de Datos (Room)

### Reglas:

* Entities solo viven en `core/database`
* ❌ Nunca salen a UI
* Usar tipos correctos:

```kotlin
val createdAt: Long   // ✅ correcto
val createdAt: String // ❌ incorrecto
```

---

## 🔥 4.7 Inyección de Dependencias (Hilt)

❌ PROHIBIDO:

```kotlin
AppDatabase.obtenerInstancia(context)
```

✅ OBLIGATORIO:

```kotlin
@Provides
fun provideDatabase(...)
```

---

# 5. 🔥 Mappers (REGLA CLAVE)

### ❗ SIEMPRE mapear:

```text
Entity → UI Model
```

---

## Ejemplo:

```kotlin
fun BloqueConTotal.toUI(): BolsilloUI {
    return BolsilloUI(
        id = bloque.id,
        nombre = bloque.nombre,
        tipo = bloque.tipo ?: "GASTO",
        ejecutado = totalCalculado ?: 0.0,
        color = parseColor(bloque.color),
        imagenPath = bloque.imagen
    )
}
```

---

# 6. 🧩 Modelos (SEPARACIÓN OBLIGATORIA)

```text
Entity        → Base de datos
Domain Model  → Lógica
UI Model      → Pantalla
```

---

# 7. 🧰 Core/Common (ORGANIZACIÓN PRO)

```text
common/
├── extensions/
│   ├── DoubleExtensions.kt
│   └── StringExtensions.kt
│
├── formatters/
│   ├── FormatoMoneda.kt
│   └── FormatoFecha.kt
│
├── storage/
│   └── ImageStorageManager.kt
│
└── utils/
    └── Helpers.kt
```

---

## Ejemplo extensión:

```kotlin
fun Double.aMoneda(): String
```

---

# 8. 🧨 Reglas Críticas (Resumen Rápido)

### ❌ Nunca:

* UI usando Entity
* ViewModel accediendo a DB directo
* lógica en UI
* parseos en UI

---

### ✅ Siempre:

* usar UseCases
* usar mappers
* usar UI Models
* inyectar dependencias
* separar capas

---

# 9. 🧠 Ejemplo Completo (Flujo Real)

```kotlin
// UseCase
class ObtenerBolsillosUseCase {
    operator fun invoke(): Flow<List<BloqueConTotal>>
}
```

```kotlin
// ViewModel
val estado = useCase()
    .map { lista -> lista.map { it.toUI() } }
```

```kotlin
// UI
items(lista) {
    BolsilloCard(bolsillo = it)
}
```

---

# 🏁 CONCLUSIÓN

Juni, con esta guía:

👉 ya no estás haciendo “apps de práctica”
👉 estás construyendo **arquitectura escalable real**

Esto te permite:

* escalar features sin romper otras
* reutilizar lógica
* cambiar DB sin dolor
* mantener código limpio

