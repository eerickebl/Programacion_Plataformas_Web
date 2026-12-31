# Carrito de compras – Backend con Spring Boot

Práctica 04 – Fase I de Programación y Plataformas Web (Universidad Politécnica Salesiana).
Autor: Erick Andres Bermeo Lucero.

API REST para gestionar clientes, productos y carritos de compras. Cada carrito pertenece a un
cliente y guarda su fecha de creación, sus productos y la cantidad de cada uno.

## Requisitos

- Java 17 o superior (`java -version`)
- Conexión a Internet la primera vez, para descargar las dependencias
- Postman, para ejecutar las pruebas

No hace falta instalar Maven: el proyecto incluye Maven Wrapper.

## Ejecución

```bash
git clone https://github.com/eerickebl/Programacion_Plataformas_Web.git
cd Programacion_Plataformas_Web/Practica04/carrito-compras
```

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Linux o macOS:

```bash
./mvnw spring-boot:run
```

La API queda en `http://localhost:8080`. Se detiene con `Ctrl + C`.

Pruebas automáticas: `.\mvnw.cmd test`

## Configuración

Está en `src/main/resources/application.properties`.

| Propiedad | Valor |
|---|---|
| Puerto | `8080` |
| Consola H2 | `http://localhost:8080/h2-console` |
| JDBC URL | `jdbc:h2:mem:carritodb` |
| Usuario | `sa` |
| Contraseña | (vacía) |

La base está en memoria: Hibernate crea las tablas al iniciar y los datos se borran al detener la aplicación.

## Estructura

```
src/main/java/ec/edu/ups/carrito
├── controlador   Recibe las peticiones HTTP y define rutas y códigos de respuesta
├── servicio      Lógica de la aplicación, transacciones y conversión entidad-DTO
├── repositorio   Acceso a datos con Spring Data JPA y consultas JPQL
├── modelo        Entidades JPA
├── dto           Datos de entrada y salida de la API
└── excepcion     Excepciones propias y manejador global
```

## Modelo

![Diagrama de clases](docs/diagrama-clases.png)

![Modelo de datos](docs/modelo-datos.png)

## Servicios web

| Método | Ruta | Descripción | Éxito |
|---|---|---|---|
| POST | `/api/clientes` | Registrar cliente | 201 |
| PUT | `/api/clientes/{identificacion}` | Actualizar cliente | 200 |
| GET | `/api/clientes/{identificacion}` | Consultar cliente | 200 |
| GET | `/api/clientes` | Listar clientes | 200 |
| GET | `/api/clientes/buscar?texto=` | Buscar por nombres o apellidos | 200 |
| GET | `/api/clientes/{identificacion}/carritos` | Carritos de un cliente | 200 |
| POST | `/api/productos` | Registrar producto | 201 |
| PUT | `/api/productos/{codigo}` | Actualizar producto | 200 |
| GET | `/api/productos/{codigo}` | Consultar producto | 200 |
| GET | `/api/productos` | Listar productos | 200 |
| GET | `/api/productos/buscar?nombre=` | Buscar por nombre | 200 |
| GET | `/api/productos/precio?minimo=&maximo=` | Buscar por rango de precio (incluye los límites) | 200 |
| POST | `/api/carritos` | Crear carrito | 201 |
| GET | `/api/carritos` | Listar carritos | 200 |
| GET | `/api/carritos/{id}` | Consultar carrito con su cliente | 200 |
| POST | `/api/carritos/{id}/productos` | Agregar producto al carrito | 201 |
| PUT | `/api/carritos/{id}/productos/{codigo}` | Actualizar cantidad | 200 |
| GET | `/api/carritos/{id}/productos` | Productos del carrito | 200 |

Errores: `404` si el recurso no existe y `409` si el registro está repetido o incumple una restricción de la base.

## Pruebas con Postman

1. Inicie la aplicación (o reiníciela, para que la base esté vacía).
2. En Postman, use **Import** con `postman/carrito-compras.postman_collection.json`.
3. Ejecute la colección completa, en orden, con **Run**.

Las carpetas P1 a P19 corresponden a los escenarios de la guía. Cada petición verifica el código HTTP y los datos.
La prueba P20 se realiza en la consola de H2.
