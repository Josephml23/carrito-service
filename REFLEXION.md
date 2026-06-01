1. ¿Qué hubiera pasado con el diseño y el código?
   Si hubiera desarrollado toda la lógica de CartService de forma anticipada, muy probablemente habría caído en la sobreingeniería. Al programar sin restricciones previas, los desarrolladores tendemos a añadir funcionalidades innecesarias ("por si acaso") que el negocio no ha solicitado, rompiendo el principio YAGNI (You Aren't Gonna Need It).

Además, el código resultante habría sido más propenso a acoplamientos rígidos. Al no diseñar pensando en "cómo voy a probar esta clase", se suelen omitir interfaces o inyecciones de dependencias, haciendo que la arquitectura final sea difícil de aislar y de mantener en el futuro.

2. ¿Qué se habría perdido en el proceso?
   Confianza absoluta en los cambios (Red flags inmediatas): Al no tener el ciclo controlado Red-Green, se pierde la certeza de saber exactamente qué línea de código rompió el sistema. TDD actúa como una red de seguridad en tiempo real.

La perspectiva de "El código como cliente": Escribir la prueba primero te obliga a usar tu propia API antes de que exista. Si la prueba es difícil de escribir, significa que tu código iba a ser difícil de usar para otros desarrolladores. Escribir el código antes destruye esta retroalimentación de diseño.

Precisión en el manejo de casos críticos (Fronteras): Al validar reglas de negocio delicadas (como si el descuento aplica en un total de exactamente 100.0 o superior, o la gestión de objetos nulos), la programación tradicional suele olvidar estos escenarios límite. TDD asegura una cobertura del 100% sobre la especificación técnica.

Tiempo en depuración (Debugging): Desarrollar a ciegas significa pasar largas sesiones rastreando errores con System.out.println o el depurador del IDE al final del día. Con TDD, el error se localiza y corrige en segundos, directamente en la consola de compilación.