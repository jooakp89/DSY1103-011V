Proyecto Semestral: Sistema de Gestión de Aforo Inteligente "GymFlow"
Identificación del problema
Los gimnasios modernos han aumentado su cantidad de usuarios debido a la creciente preocupación por la salud y el bienestar. Sin embargo, este aumento ha generado problemas en la gestión del espacio y el uso de máquinas dentro de las sucursales.
Actualmente, la mayoría de los gimnasios no cuentan con sistemas digitales que permitan visualizar en tiempo real el nivel de ocupación, lo que provoca desorganización y mala experiencia para los usuarios.
Declaración del problema: La falta de información en tiempo real sobre el flujo de personas en las distintas sucursales genera ineficiencia en la planificación de los entrenamientos y una mala experiencia de usuario para los socios.
Actores involucrados:
Socio (Cliente): Persona que desea entrenar y necesita saber qué sucursal o máquina está menos congestionada/utilizada
Administrador de Sucursal: Encargado de monitorear el aforo y gestionar los accesos mediante el totem.
Sistema de Acceso (Tótem): Dispositivo que escanea el QR y valida la entrada/salida.
Requerimientos del sistema
Requerimientos funcionales 
RF01: Registrar un nuevo socio con nombre, correo y plan de suscripción.
RF02: Autenticar usuarios mediante credenciales seguras.
RF03: Visualizar lista de sucursales cercanas mediante geolocalización.
RF04: Consultar el porcentaje de aforo actual de una sucursal específica.
RF05: Generar un código QR dinámico para el acceso diario del socio.
RF06: Registrar la entrada de un usuario mediante el escaneo del QR.
RF07: Registrar la salida de un usuario para liberar cupo en el aforo.
RF08: Mostrar historial de visitas del usuario.
RF09: Gestionar el catálogo de sucursales (CRUD) por parte del administrador.
RF10: Emitir alertas cuando una sucursal alcance el 90% de su capacidad.
RF11: Permitir al usuario marcar una sucursal como "Favorita".
RF12: Visualizar gráficos de horarios punta históricos por sucursal.
RF13: Validar que el socio tenga su mensualidad al día para generar el QR.
RF14: Actualizar automáticamente el contador de personas en la app al detectar un ingreso.
RF15: Generar reportes diarios de flujo de personas para la administración.

Requerimientos no funcionales
RNF01: Los microservicios deben ser independientes y tener su propia base de datos.
RNF02: El tiempo de respuesta para la validación del QR debe ser menor a 500 ms.
RNF03: La comunicación entre servicios se realizará mediante Feign Client.
RNF04: El sistema debe manejar errores HTTP estándar (400, 404, 500).
RNF05: Uso de logs para trazabilidad de ingresos y salidas.
Solución Propuesta
La solución se basa en una arquitectura distribuida donde cada funcionalidad clave del sistema se encuentra desacoplada en microservicios independientes. Esto permite escalar de forma diferenciada componentes críticos como el control de acceso o el monitoreo de aforo. 
Justificación de microservicios 
Se opta por una arquitectura de microservicios debido a la necesidad de escalabilidad y disponibilidad. Por ejemplo, el servicio de generación de QR debe mantenerse operativo incluso si el servicio de estadísticas falla. Además, cada dominio (usuarios, sucursales, accesos, pagos) tiene responsabilidades claras que pueden separarse en servicios independientes. 






4. Historias de Usuario 
Historia 1: Como Socio, quiero generar un código QR, para entrar rápidamente al gimnasio sin contacto manual.
Criterio de aceptación: Dado que el socio tiene plan activo, cuando presiona "Generar acceso", entonces el sistema retorna un ID de acceso único y un código QR.
Historia 2: Como Socio, quiero ver el aforo de mi gimnasio, para decidir a qué hora me conviene ir a entrenar.
Criterio de aceptación: Dado que el usuario abre la app, cuando selecciona una sucursal, entonces el sistema muestra el número de personas presentes actualmente.


Historia 3:Como administrador, quiero registrar una sucursal, para gestionar nuevas ubicaciones.

Historia 4:Como sistema, quiero validar el pago del usuario, para permitir o bloquear su acceso.
            Historia 5:Como socio, quiero ver mi historial de visitas, para monitorear mi actividad.
Historia 6
Como administrador, quiero ver reportes diarios, para analizar el uso del gimnasio. 
Historia 7
Como socio, quiero marcar sucursales favoritas, para acceder rápido a ellas. 
Historia 8
Como sistema, quiero enviar alertas cuando el aforo esté alto, para prevenir saturación. 








5. Definición de Microservicios
Microservicio
Responsabilidad
Entidades JPA
Endpoints clave
1. user-service
Gestión de socios y perfiles.
User, Profile
POST /users, GET /users/{id}
2. branch-service
Gestión de sucursales y ubicación.
Branch, Address
GET /branches, POST /branches
3. access-service
Generación y validación de QRs.
AccessToken, Log
POST /access/generate
4. capacity-service
Control de aforo en tiempo real.
CapacityCounter
GET /capacity/{branchId}
5. membership-service
Estado de pagos y suscripciones.
Plan, Payment
GET /membership/status/{userId}
6. qr-generator-service
Lógica de creación de códigos QR.
QRData
POST /qr/create
7. notification-service
Alertas de aforo y recordatorios.
Notification
POST /notify
8. statistics-service
Datos históricos y reportes.
Statistics, Report
GET /stats/history/{branchId}
9. auth-service
Seguridad y tokens JWT.
Account, Role
POST /auth/login
10. favorite-service
Gestión de sucursales favoritas.
FavoriteBranch
POST /favorites, GET /favorites





6. Checklist de entrega — Evaluación
- Identificación del problema con actores definidos
      Cumple (incluye actores claros y problema definido, aunque se recomienda agregar más contexto del dominio)
 -Mínimo 15 RF y 5 RNF numerados y verificables
        Cumple completamente
-Solución propuesta con diagrama de arquitectura
             No cumple (falta diagrama y mayor desarrollo de la solución)
- Mínimo 8 historias de usuario con criterios de aceptación
          No cumple (solo se presentan 2 historias de usuario)
- Mínimo 10 microservicios definidos con plantilla completa
- Cumple parcialmente (hay 10 microservicios, pero faltan detalles como endpoints            completos, comunicación entre servicios y base de datos)
- Al menos 2–3 servicios con comunicación inter-servicio identificada
           No cumple (no se especifica explícitamente la comunicación entre microservicios)
- Documento incluido en el repositorio GitHub (README.md o PDF adjunto)
           No verificable
