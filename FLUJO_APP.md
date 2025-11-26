# Flujo de la Aplicación - Gestión de Gastos MVI

## 📱 Pantallas Principales

### 1. **Pantalla Principal: Lista de Gastos** (`ExpenseListScreen`)
**Ruta:** `/expense_list` (Pantalla inicial)

**Funcionalidades:**
- ✅ Ver lista de gastos ordenados por fecha (descendente - más recientes primero)
- ✅ Mostrar información de cada gasto:
  - Descripción
  - Monto (Bs)
  - Categoría (con color/badge)
  - Fecha (formato legible)
- ✅ Mostrar totales:
  - **Total General**: Suma de todos los gastos
  - **Total por Categoría**: Cuando hay un filtro activo
- ✅ Filtro por categoría:
  - Chips/Selector de categorías en la parte superior
  - Opción "Todas" para ver todos los gastos
  - Al seleccionar una categoría → filtrar lista
- ✅ Acciones:
  - Botón FAB (+) para agregar nuevo gasto
  - Botón en TopBar para gestionar categorías

**Estados:**
- Cargando datos
- Lista vacía (sin gastos)
- Lista con gastos
- Error al cargar

---

### 2. **Pantalla: Formulario de Gasto** (`ExpenseFormScreen`)
**Ruta:** `/expense_form`

**Funcionalidades:**
- ✅ Campos del formulario:
  - **Monto** (Bs) - Campo numérico, obligatorio, > 0
  - **Descripción** - Campo de texto, opcional
  - **Categoría** - Selector dropdown, **OBLIGATORIO**
  - **Fecha** - Por defecto: fecha actual (puede ser editable o no)
- ✅ Validaciones:
  - Monto debe ser un número válido > 0
  - Categoría debe estar seleccionada
- ✅ Acciones:
  - Botón "Guardar" - Guarda el gasto y regresa a la lista
  - Botón "Cancelar" / Back - Regresa sin guardar
- ✅ Comportamiento:
  - Al guardar exitosamente → Navegar de vuelta a la lista
  - Mostrar mensaje de error si hay validaciones fallidas

**Estados:**
- Formulario vacío
- Formulario con datos
- Guardando
- Error de validación
- Guardado exitoso

---

### 3. **Pantalla: Gestión de Categorías** (`CategoryListScreen`)
**Ruta:** `/category_list`

**Funcionalidades:**
- ✅ Lista de categorías existentes:
  - Mostrar nombre de la categoría
  - Mostrar color asociado (visual)
  - Botón para eliminar cada categoría
- ✅ Crear nueva categoría:
  - Botón FAB (+) para abrir diálogo
  - Diálogo con campos:
    - **Nombre** (obligatorio)
    - **Color Hex** (selector o input)
- ✅ Acciones:
  - Botón Back/Volver → Regresa a la lista de gastos
  - Eliminar categoría (con confirmación opcional)

**Estados:**
- Lista vacía (sin categorías)
- Lista con categorías
- Diálogo de agregar abierto
- Eliminando categoría

---

## 🔄 Flujos de Navegación

### Flujo Principal: Gestión de Gastos
```
[MainActivity]
    ↓
[ExpenseListScreen] ←──┐
    │                    │
    ├─ FAB (+) ────────→ [ExpenseFormScreen] ──→ (guardar) ──┘
    │
    └─ Icono Categorías → [CategoryListScreen] ──→ (back) ────┘
```

### Flujo Detallado:

1. **Inicio de la App**
   - Abre directamente en `ExpenseListScreen`
   - Carga automáticamente los gastos y categorías

2. **Agregar Gasto**
   - Usuario toca FAB (+) en `ExpenseListScreen`
   - Navega a `ExpenseFormScreen`
   - Usuario completa el formulario
   - Usuario toca "Guardar"
   - Si válido → Guarda en BD → Regresa a `ExpenseListScreen` (lista actualizada)
   - Si inválido → Muestra error → Permanece en formulario

3. **Filtrar por Categoría**
   - Usuario toca un chip de categoría en `ExpenseListScreen`
   - La lista se filtra automáticamente
   - Se actualiza el total por categoría
   - Usuario puede tocar "Todas" para quitar el filtro

4. **Gestionar Categorías**
   - Usuario toca icono de categorías en TopBar
   - Navega a `CategoryListScreen`
   - Puede:
     - Ver todas las categorías
     - Agregar nueva categoría (FAB +)
     - Eliminar categoría existente
   - Usuario toca Back → Regresa a `ExpenseListScreen`

---

## 🎯 Casos de Uso Principales

### CU1: Registrar un Gasto
1. Usuario está en la lista de gastos
2. Toca el botón "+"
3. Se abre el formulario
4. Ingresa monto, descripción, selecciona categoría
5. Toca "Guardar"
6. El gasto se guarda y aparece en la lista

### CU2: Ver Gastos Filtrados
1. Usuario está en la lista de gastos
2. Toca un chip de categoría (ej: "Comida")
3. La lista muestra solo gastos de esa categoría
4. Se actualiza el total por categoría
5. Puede tocar "Todas" para ver todos de nuevo

### CU3: Ver Totales
1. Usuario está en la lista de gastos
2. Ve el "Total General" siempre visible
3. Si filtra por categoría, también ve "Total Categoría"

### CU4: Crear Categoría
1. Usuario está en la lista de gastos
2. Toca el icono de categorías
3. Toca el botón "+"
4. Ingresa nombre y color
5. Guarda la categoría
6. La categoría aparece en la lista y está disponible para usar

### CU5: Eliminar Categoría
1. Usuario está en gestión de categorías
2. Toca "Eliminar" en una categoría
3. La categoría se elimina
4. Los gastos asociados se mantienen (o se eliminan según regla de negocio)

---

## 📊 Estados y Transiciones

### ExpenseListScreen
- **Estado Inicial**: Cargando datos
- **Estado Normal**: Mostrando lista de gastos
- **Estado Vacío**: Sin gastos (mensaje amigable)
- **Estado Filtrado**: Lista filtrada por categoría
- **Estado Error**: Error al cargar datos

### ExpenseFormScreen
- **Estado Inicial**: Formulario vacío
- **Estado Editando**: Usuario completando campos
- **Estado Validando**: Validando datos antes de guardar
- **Estado Guardando**: Procesando guardado
- **Estado Exitoso**: Guardado exitoso → Navegar back
- **Estado Error**: Error de validación o guardado

### CategoryListScreen
- **Estado Inicial**: Cargando categorías
- **Estado Normal**: Mostrando lista de categorías
- **Estado Vacío**: Sin categorías
- **Estado Diálogo Abierto**: Mostrando formulario de nueva categoría
- **Estado Eliminando**: Procesando eliminación

---

## 🎨 Mejoras de UX Sugeridas

1. **Feedback Visual**
   - Animaciones suaves en transiciones
   - Indicadores de carga
   - Mensajes de confirmación
   - Snackbars para acciones exitosas/errores

2. **Estados Vacíos**
   - Ilustraciones o iconos cuando no hay datos
   - Mensajes motivadores
   - CTAs claros (ej: "Agregar tu primer gasto")

3. **Validaciones en Tiempo Real**
   - Validar campos mientras el usuario escribe
   - Mostrar errores de forma clara
   - Deshabilitar botón guardar si hay errores

4. **Navegación Mejorada**
   - Confirmación antes de descartar cambios
   - Deep linking (futuro)
   - Navegación con argumentos (editar gasto, futuro)

---

## 🔮 Funcionalidades Futuras (Opcional)

- Editar gasto existente
- Eliminar gasto
- Gráficos/estadísticas
- Exportar datos
- Búsqueda de gastos
- Filtros avanzados (por rango de fechas, monto, etc.)
- Modo oscuro
- Multi-idioma

---

## 📝 Notas Técnicas

- **Arquitectura**: MVI (Model-View-Intent)
- **Navegación**: Navigation Compose
- **Estado**: StateFlow + Compose State
- **Persistencia**: Room Database
- **UI**: Jetpack Compose + Material 3

