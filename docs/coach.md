# 🧠 Arquitectura del Coach Financiero – Daniq

Este documento define la estructura, responsabilidades y reglas del **Coach Financiero**, un sistema inteligente basado en **DDD + Clean Architecture**.

---

# 🎯 1. Naturaleza del Coach

El Coach ES:

> 🧠 Motor de decisiones
> ⚙️ Sistema de reglas
> 💬 Generador de comunicación
> 🔔 Orquestador de interacción

---

# 🧩 2. Ubicación en la Arquitectura

```text
features/
└── coach/
```

✔ Feature independiente
✔ Reutilizable desde toda la app mediante UseCases
❌ NO pertenece a `core`

---

# 🏗️ 3. Estructura del Módulo + Responsabilidades

```text
coach/
├── ui/
├── viewmodel/
├── domain/
└── data/
```

---

## 🖥️ 3.1 UI

```text
ui/
├── components/
└── screens/
```

### 🔹 `components/`

* Widgets reutilizables (ej: `CoachWidget`)
* Solo renderizan datos
* ❌ SIN lógica

### 🔹 `screens/` (futuro)

* Pantallas completas (ej: chat con el coach)
* Manejan layout
* ❌ SIN lógica de negocio

---

## 🧠 3.2 ViewModel

```text
viewmodel/
```

Responsabilidades:

* Consumir UseCases
* Manejar estado
* Transformar datos a UI Models

❌ PROHIBIDO:

* lógica de negocio
* acceso a DB

---

## 🧠 3.3 Domain (EL CORAZÓN)

```text
domain/
├── model/
├── rules/
├── engine/
├── personality/
├── templates/
└── usecases/
```

---

### 🔹 `model/`

Contiene:

* `Consejo`
* `ContextoFinanciero`
* `EstadoCoach`

Responsabilidad:

* Representar el estado del sistema
* Modelar la información del coach

---

### 🔹 `rules/`

Contiene:

* Todas las reglas financieras (+80)

Responsabilidad:

* Evaluar condiciones específicas
* Generar `Consejo`

✔ Cada regla es independiente
❌ NO lógica mezclada

---

### 🔹 `engine/`

Contiene:

* `RuleEngine`
* `CoachOrchestrator`
* `PriorizadorConsejos`

Responsabilidad:

* Ejecutar reglas
* Unificar resultados
* Filtrar y priorizar consejos
* Decidir comportamiento del coach

👉 Es el **cerebro del sistema**

---

### 🔹 `personality/`

Contiene:

* `PerfilCoach`
* lógica de adaptación de tono

Responsabilidad:

* Definir cómo se comunica el coach
* Adaptar comportamiento según usuario

---

### 🔹 `templates/`

Contiene:

* `PlantillaMensaje`
* `SelectorPlantillas`

Responsabilidad:

* Convertir consejos en mensajes humanos
* Evitar repetición
* Generar variaciones

---

### 🔹 `usecases/`

Contiene:

* `GenerarConsejosUseCase`
* `ObtenerConsejoRapidoUseCase`
* `EvaluarEventoFinancieroUseCase`

Responsabilidad:

* Orquestar flujo del coach
* Ser punto de entrada desde ViewModel

---

## ⚙️ 3.4 Data

```text
data/
```

Contiene:

* `CoachRepositoryImpl`
* `NotificationService`
* `MessageGenerator`

Responsabilidad:

* Conectar con DB u otros repositorios
* Enviar notificaciones
* Integrar IA (opcional)
* Generar mensajes finales

❌ PROHIBIDO:

* lógica de negocio crítica

---

# 🔄 4. Flujo del Coach

```text
Evento (gasto, login, tiempo)
   ↓
UseCase
   ↓
ContextoFinanciero
   ↓
RuleEngine
   ↓
Consejos
   ↓
Orchestrator
   ↓
Templates / IA
   ↓
UI o Notificación
```

---

# 🔥 5. Reglas Críticas

## ❌ PROHIBIDO

* lógica en UI
* reglas fuera de `rules/`
* acceso directo a DB
* mezclar dominio con notificaciones
* ifs gigantes
* mensajes hardcodeados sin estructura

---

## ✅ OBLIGATORIO

* usar UseCases
* separar reglas
* usar engine para orquestar
* usar templates o IA
* manejar estado del coach
* evitar repetición de mensajes

---

# 🧠 6. Principios del Sistema

El Coach debe ser:

* ✔ reactivo
* ✔ adaptable
* ✔ no invasivo
* ✔ basado en datos reales
* ✔ escalable

---

# 🏁 CONCLUSIÓN

El Coach es un sistema completo dentro de Daniq:

> Inteligente, desacoplado y escalable

Permite:

* analizar comportamiento financiero
* generar recomendaciones
* comunicarse de forma natural
* evolucionar sin romper la app

---

👉 Esto convierte a Daniq en un producto con inteligencia real
