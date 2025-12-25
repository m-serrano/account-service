# account-service
Microservicio de Cuentas

## Descripcion de arquitectura

Se trata de 3 microservicios creados usando el framework quarkus 3.30 los cuales
siguen un modelo de Base de Datos por Microservicio para garantizar el desacoplamiento.
La comunicación principal para la transferencia es Asíncrona (Event-Driven) mediante Kafka
para asegurar la consistencia de eventos.

### customer-service:
https://github.com/m-serrano/customer-service

Expone la identidad del Customer.

### account-service:
https://github.com/m-serrano/account-service

Acceso a los Accounts que poseen los Customers.

### transaction-service:
https://github.com/m-serrano/transaction-service

Orquestador de transacciones de dinero entre cuentas y emisor de eventos.
Tiene la funciona adicional de permitir generar tokens jwt reqeuridos para invocar algunos endpoints.

## Endpoints disponibles

1. GET http://localhost:8081/account/{accountNumber} [requiere autenticacion con bearer token jwt]

   Consultar un account, requiriendo el accountNumber.

2. GET http://localhost:8081/account/customer/{customerId} [requiere autenticacion con bearer token jwt]

   Consultar un account, requiriendo el customerId.

3. GET http://localhost:8081/q/health

   Health check

4. GET http://localhost:8081/q/metrics


## Ejemplos de uso

1. Generar token JWT (En https://github.com/m-serrano/transaction-service)
    ``` BASH
   curl --request POST \
    --url http://localhost:8082/security/token \
    --header 'content-type: application/json' \
    --data '{
    "email": "user2@email.com"
    }'
    ```
2. Consultar un account, requiriendo el accountNumber.
   ``` BASH
    curl --request GET \
    --url http://localhost:8081/account/100002000001 \
    --header 'Authorization: Bearer TOKEN_JWT'
   ```
3. Consultar un account, requiriendo el customerId.
   ``` BASH
    curl --request GET \
    --url http://localhost:8081/account/customer/1000 \
    --header 'Authorization: Bearer TOKEN_JWT'
   ```
4. Health Check
   ``` BASH
    curl --request GET \
    --url http://localhost:8081/q/health
   ```
5. Metrics
   ``` BASH
    curl --request GET \
    --url http://localhost:8081/q/metrics
   ```

## Credenciales y datos de prueba

En la base de datos de customer-service (Lista de customers):
```SQL
INSERT INTO CUSTOMER (id, name, document, email, role, status)
VALUES ('1000', 'User1', '1000000', 'user1@email.com', 'ROLE_USER', 'ACTIVE');

INSERT INTO CUSTOMER (id, name, document, email, role, status)
VALUES ('1001', 'User2', '1001000', 'user2@email.com', 'ROLE_USER', 'ACTIVE');

INSERT INTO CUSTOMER (id, name, document, email, role, status)
VALUES ('1002', 'User3', '1002000', 'user3@email.com', 'ROLE_ADMIN', 'ACTIVE');
```

En la base de datos de account-service (Lista de cuentas):
```SQL
INSERT INTO ACCOUNTS(accountNumber, customerId, balance, type, status)
VALUES ('100002000001', '1000', 20000, 'SAVINGS', 'ACTIVE');

INSERT INTO ACCOUNTS(accountNumber, customerId, balance, type, status)
VALUES ('100002000002', '1001', 30000, 'SAVINGS', 'ACTIVE');

INSERT INTO ACCOUNTS(accountNumber, customerId, balance, type, status)
VALUES ('100002000003', '1002', 10000, 'CHECKING', 'ACTIVE' );
```

## Requerimientos

- JDK 17+
- GraalVM
- Colima o Docker

# Instrucciones de ejecución

Para levantar cada proyecto ejecutar este comando:

> ./mvnw quarkus:dev

# NOTA Importante: 
Esperar a que levante cada servicio antes de seguir con el siguiente, para que no se 
dupliquen las instancias de kafka que estan configuradas en account-service y 
transaction-service. Caso contrario las transferencias podrian quedar en estatus PENDING

