# 🛡️ Jetpack Compose: Input Validation & QA Lab

Un pequeño laboratorio interactivo en Android enfocado en la validación estricta de datos, el manejo de estados en la UI y la prevención de crashes.

## 🎯 El Reto
El objetivo principal de este proyecto fue construir un campo de entrada (input) capaz de resistir el comportamiento impredecible del usuario y posibles vectores de error. La aplicación fue sometida a pruebas inyectando:
* Caracteres alfanuméricos y símbolos especiales (ej. `&%$`, `100USD`).
* Espacios en blanco invisibles, saltos de línea (Enters) y envíos completamente vacíos.
* Múltiples formatos de decimales y cadenas inválidas.

## 🚀 Mejoras Implementadas en el Proceso
Durante el desarrollo, la lógica base evolucionó hacia un sistema mucho más robusto:

1. **Sanitización Temprana (Trim & Empty Check):** Se implementó `.trim()` para limpiar la entrada del usuario antes de cualquier evaluación. Esto solucionó un falso positivo donde los espacios en blanco eran interpretados erróneamente como un valor por defecto (`0.0`), mejorando la precisión y la experiencia de usuario (UX).
2. **Prevención de Crashes (`runCatching`):** Se blindó la conversión de tipos (`String` a `Double`). En lugar de permitir que una letra rompiera la aplicación (Crash), el error es capturado internamente y transformado en un mensaje de "Ataque Bloqueado".
3. **Feedback Visual Reactivo:** La consola de estado cambia dinámicamente según la severidad del input:
    * 🟢 **Verde:** Valores numéricos válidos procesados con éxito.
    * 🟠 **Naranja:** Advertencia por envíos vacíos o solo espacios.
    * 🔴 **Rojo:** Bloqueo de seguridad ante formatos incorrectos o letras.

## 🛠️ Tecnologías Aplicadas
* **Kotlin:** Lógica de validación, control de flujo y manejo seguro de excepciones.
* **Jetpack Compose:** Interfaz de usuario declarativa, manejo de recomposición de pantalla usando `remember` y `mutableStateOf`.

## 💡 Reflexión Técnica
Este proyecto es una práctica directa de cómo la mentalidad de calidad y aseguramiento (QA) debe integrarse desde el momento en que se escribe el código. La estabilidad no se prueba al final, se programa desde el primer campo de texto.# Laboratorio-QA-Compose
## 📝 Versiones
- **v1.1 (Feb 2026):** Añadido historial con LazyColumn y manejo de estado con lista inmutable.
- v1.0: Versión inicial.
