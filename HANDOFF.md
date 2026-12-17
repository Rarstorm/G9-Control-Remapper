# HANDOFF — G9 Control Remapper

> Documento para retomar en otra sesión. Estado al 16-12-2026.

## Dónde está todo

- Repo: `C:\Users\Roberto\Proyectos\G9 Control Remapper\G9Control` (rama `g9-remap-v2`).
- Clon de referencia, solo lectura: `C:\Users\Roberto\Proyectos\G9 Control Remapper\G9Control-upstream`.
- Firma y respaldos: `C:\Users\Roberto\OneDrive\Documentos\G9Control-firma\` (keystore, `keystore.properties`, credenciales). No mover ni imprimir.
- Wiki personal: `C:\Users\Roberto\OneDrive\Documentos\LLM Wiki\wiki\personal\default\`. `00-estado-default.md` es el mapa vivo.
- GitHub: https://github.com/Rarstorm/G9-Control-Remapper — rama `g9-remap-v2` al día (`5ad4caf`).

## Estado del código

- Versión 1.4.24 (`versionCode` 52). Rama `g9-remap-v2`, árbol limpio.
- 16-12-2026: luces LED del control sincronizadas con la batería del dispositivo (`BatteryLedSync.kt`): gradiente de 5 colores de verde brillante (100 %) a púrpura (0 %); interruptor «Sincronizar con la batería» en la página Luces; las tiras conservan su efecto (fijo/respiración) y el botón Home (solo admite fijo) cambia solo cuando el color cambia de verdad (cuida su memoria); con la sincronización activa, el brillo (lum 0–100 %) de tiras y Home sigue ajustable; el byte de brillo del protocolo no se aplica en luz fija ni lo envía Home.
- El 16-12-2026 se commiteó y subió el trabajo del 29-11 (`742560d`): barra de modo de seguridad con «Reconectar», log de depuración persistente, punto del modo Android en amarillo y texto aclaratorio de ajustes restringidos.
- Compila: `gradlew compileDebugKotlin --offline` → BUILD SUCCESSFUL. JDK 17 en `C:\Users\Roberto\AppData\Local\Android\jdk-17`.

## Pendientes (orden sugerido)

1. Watchdog del modo de seguridad: `lastConnectTime` y `loopCount` en `G9Usb.kt` sin usar; `isSafetyMode` nunca pasa a `true`, así que la barra roja nunca aparece.
2. `Setup.kt`: el texto de la bienvenida en inglés sigue con la versión vieja.
3. El log de depuración (`g9_debug.log`) escribe siempre y sin límite.
4. MR a fdroiddata !59575 (https://gitlab.com/fdroid/fdroiddata/-/merge_requests/59575), esperando al equipo de F-Droid.

## Reglas de Roberto

- NO construir el APK sin orden explícita; el build se ejecuta solo con el modelo pagado.
- Ediciones quirúrgicas, no reescrituras.
- Cada hito = commit + push. Anotar hallazgos aquí y en PROGRESS.md.

## Dónde leer más

- `PROGRESS.md`: historial por rondas. `PLAN.md`: arquitectura y fases. `CONTEXTO.md`: protocolo del control.
