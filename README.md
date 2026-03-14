# BTG Funds API

Este es un proyecto backend construido con Java 21 y Spring Boot, diseñado como una prueba técnica.
Implementa una forma simplificada de **Arquitectura Hexagonal**, dividiendo la aplicación en las capas de Infraestructura, Aplicación y Dominio.

## Tecnologías Principales
- Java 21
- Spring Boot 3.x
- Gradle (reemplazando Maven según lo solicitado)
- MongoDB
- JUnit 5 / Mockito para pruebas unitarias
- Docker
- AWS CloudFormation

## Requisitos Previos
1. **Java 21** instalado y configurado en tu `JAVA_HOME`.
2. **Docker** para base de datos y despliegue (opcional local).
3. **MongoDB** en ejecución local en el puerto `27017` (puedes ejecutarlo con Docker).

## Instrucciones de Ejecución

### 1. Levantar Base de Datos MongoDB:
Si no tienes MongoDB localmente, puede levantarse usando Docker:
```bash
docker run -d -p 27017:27017 --name mongo-btg mongo:latest
```

### 2. Compilar y Ejecutar la API:
En la raíz del proyecto (donde se encuentra `build.gradle`), puedes correr el proyecto utilizando el Gradle Wrapper incluido:
```bash
./gradlew bootRun
```
*Si estás en Windows:*
```cmd
.\gradlew.bat bootRun
```
*(Asegúrate de que tu variable de entorno `JAVA_HOME` apunte a Java 21, para evitar conflictos de compilación).*

La aplicación arrancará automáticamente un `DataInitializer` que creará un usuario de prueba (con COP $500.000 de saldo) y los 5 fondos especificados, si la base de datos está vacía.

### 3. Ejecutar Pruebas Unitarias
Para ejecutar las pruebas que validan el `FundService` (Suscripción, cancelación y validación de saldo):
```bash
./gradlew test
```

## Arquitectura y Capas (Hexagonal Simplificada)

*   `domain/models`: Entidades base como `User`, `Fund` y `Transaction`.
*   `domain/exceptions`: Excepciones de dominio personalizadas (`InsufficientBalanceException`, etc).
*   `domain/ports`: Interfaces para interactuar con la persistencia y demás adaptadores (`UserRepository`, `FundRepository`, `NotificationPort`).
*   `domain/services`: Lógica de negocio core (casos de uso de suscripción y cancelación).
*   `application/dto`: Objetos de transferencia de datos en los requests y responses.
*   `application/usecases`: Interfaces de casos de uso de entrada.
*   `infrastructure/entities`: Mapeo directo de MongoDB (vía Spring Data).
*   `infrastructure/repositories`: Interfaces de `MongoRepository`.
*   `infrastructure/adapters`: Implementaciones de los puertos de salida interactuando con Mongo y el logger de notificaciones.
*   `adapter/rest`: Controladores REST de Spring (`FundController`, `TransactionController`) y manejo global de excepciones.

## Endpoints Disponibles

### 1. Consultar todos los fondos
**GET** `/funds`
Retorna todos los fondos disponibles para suscripción.

### 2. Suscribirse a un fondo
**POST** `/funds/subscribe`
Body (JSON):
```json
{
  "userId": "id_del_usuario",
  "fundId": "id_del_fondo",
  "amount": 100000
}
```

### 3. Cancelar suscripción a un fondo
**POST** `/funds/cancel`
Body (JSON):
```json
{
  "userId": "id_del_usuario",
  "fundId": "id_del_fondo"
}
```

### 4. Consultar historial de transacciones de un usuario
**GET** `/transactions/{userId}`
Devuelve todas las transacciones realizadas (Apertura `OPEN` y Cancelación `CANCEL`).

## Entregables Extra
- **Dockerfile**: Permite la construcción de la imagen conteniendo la aplicación Java 21. Se encuentra en la raíz del proyecto.
- **AWS CloudFormation (`cloudformation-template.yaml`)**: Plantilla IaaC para inicializar una instancia EC2 instalando Docker, lista para desplegar.
- **Consulta SQL (`consulta-sql.sql`)**: Sentencia solicitada para la validación relacional extra de DB.
