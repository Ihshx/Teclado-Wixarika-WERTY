# Permisos de Android

Este documento describe los permisos y autorizaciones declarados en el manifiesto de Teclado Wixárika (WERTY).

## 1. POST_NOTIFICATIONS

**Identificador:** `android.permission.POST_NOTIFICATIONS`

Permite a la aplicación mostrar notificaciones en las versiones de Android que requieren autorización del usuario.

Según la documentación técnica del proyecto, se utiliza para el recordatorio de configuración.

## 2. BIND_INPUT_METHOD

**Identificador:** `android.permission.BIND_INPUT_METHOD`

Es una protección del sistema Android aplicada al servicio de entrada de texto.

No es un permiso convencional que la aplicación solicite al usuario. Android lo utiliza para controlar qué aplicaciones pueden vincularse al servicio de teclado.

## 3. Acceso a internet

El manifiesto Android documentado no declara el permiso:

`android.permission.INTERNET`

Por tanto, la aplicación no declara ese permiso en su configuración.

## 4. Consideraciones

La activación y selección del teclado se realizan mediante los ajustes del sistema Android.

Los permisos y autorizaciones pueden variar si se modifica la aplicación en futuras versiones.

## Identificación

- **Aplicación:** Teclado Wixárika (WERTY)
- **Paquete:** `mx.wixarika.teclado`
- **Versión documentada:** 8.0
- **Desarrollador:** Chávez de la O

---

Documento complementario de la política de privacidad.
