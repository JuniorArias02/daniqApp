# 🎨 DANIQ DESIGN SYSTEM 2026

## 🎯 FILOSOFÍA

Daniq debe sentirse:

* moderna 🚀
* premium 💎
* confiable 💼
* rápida ⚡
* minimalista 🧼

La interfaz NO debe parecer una app bancaria tradicional.

Debe sentirse como una fintech moderna tipo dashboard premium.

---

# 🌙 PALETA OFICIAL

## Colores Base

### Background

```css
#09090B
```

### Surface

```css
rgba(255,255,255,0.05)
```

### Surface Hover

```css
rgba(255,255,255,0.08)
```

### Texto Principal

```css
#FAFAFA
```

### Texto Secundario

```css
#A1A1AA
```

---

## Colores Financieros

### Ingreso

```css
#22C55E
```

### Gasto

```css
#EF4444
```

### Ahorro

```css
#3B82F6
```

---

## Gradiente Principal

```css
linear-gradient(
  135deg,
  #22C55E,
  #16A34A
)
```

---

# ✨ GLASSMORPHISM

## Cards

NO usar fondos sólidos.

Usar:

```css
background: rgba(255,255,255,0.05);
backdrop-filter: blur(20px);
border: 1px solid rgba(255,255,255,0.08);
```

Sensación:

* cristal
* profundidad
* premium

---

## Sombras

```css
shadowColor: "#000";
shadowOpacity: 0.25;
shadowRadius: 24;
```

Sombras suaves.

Nunca sombras pesadas.

---

# 📦 COMPONENTES

## Border Radius

```css
24px
```

Evitar radios pequeños.

2026 usa curvas más grandes.

---

## Padding

```css
20px
```

mínimo.

Ideal:

```css
24px
```

---

# 🏠 HOME

## Hero Principal

Arriba:

```text
Hola Junior 👋
```

debajo:

```text
Saldo Total
$2.500.000
```

debajo:

```text
+12% respecto al mes pasado
```

---

## Tarjeta Principal

Glassmorphism

Con:

* saldo
* mini gráfica
* indicador mensual

Debe ocupar gran parte de la pantalla inicial.

---

## Quick Actions

Botones:

➕ Nuevo gasto

💰 Nuevo ingreso

🎯 Meta

📊 Reporte

En grid de 2x2.

---

# 📊 GRÁFICAS

Las gráficas son obligatorias.

Mostrar:

* gastos semanales
* ingresos mensuales
* categorías principales

No mostrar únicamente números.

---

# 📋 MOVIMIENTOS

Cada movimiento:

* icono circular
* nombre
* fecha
* valor

Ejemplo:

🍔 McDonald's

15 Jun

-$35.000

---

## Colores

Ingreso:

verde

Gasto:

rojo

---

# 🎯 FAB

Botón flotante circular.

Tamaño:

```css
64px
```

Con sombra suave.

Color:

```css
#22C55E
```

---

# 🔥 ANIMACIONES

Duración:

```css
200ms - 350ms
```

Usar:

* Fade
* Scale
* Slide

Evitar animaciones exageradas.

---

# 🧠 REGLAS DE ORO

❌ Muchas tarjetas

❌ Muchos bordes

❌ Demasiado texto

❌ Colores saturados

❌ Pantallas llenas

---

✅ Mucho espacio

✅ Glassmorphism

✅ Gradientes suaves

✅ Información resumida

✅ Dashboard visual

✅ Modo oscuro por defecto

✅ Gráficas visibles

✅ Experiencia premium
