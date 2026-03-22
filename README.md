Tienda - Patrones Estructurales
📌 Descripción

Proyecto desarrollado en Spring Boot que implementa múltiples patrones de diseño para modelar una tienda virtual.
Se aplican los patrones:
Adapter
Composite
Decorator
Facade
🧩 Patrones Implementados

🔹 Adapter

Permite integrar diferentes pasarelas de pago (PayPal, Stripe) bajo una misma interfaz.

🔹 Composite

Permite manejar productos individuales y categorías como una estructura jerárquica.

🔹Decorator

Permite agregar funcionalidades adicionales al procesamiento de órdenes sin modificar la clase base.

🔗 Cadena de Decoradores
Auditoria → Validacion → Logging → Base
⚙️ Funcionalidad
Logging: registra ejecución y tiempo
Validación: verifica datos de entrada
Auditoría: guarda registro de la operación
💡 Justificación

Se usa Decorator para evitar modificar el servicio base y permitir agregar funcionalidades de forma flexible.

🔹 Facade

Simplifica el uso del subsistema de notificaciones.

Servicios internos:
EmailService
SMSService
PushService
Función

Permite enviar notificaciones con una sola llamada:

notificacionFacade.notificarCompraExitosa(...)

Justificación
Reduce la complejidad y el acoplamiento del cliente con múltiples servicios.


🧪 Pruebas

Se realizaron pruebas unitarias para validar el funcionamiento de los patrones.

📸 Evidencias
![Test](img/DecoratorTest.png)
📸 Evidencia Ejecucion De Todos los Test
![Ejecucion Test](img/TodosTest.png)
