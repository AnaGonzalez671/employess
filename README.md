# employees
CRUD employees

 Servicio que permite el CRUD al catalogo de Empleados

## Tecnologias

 - Java 17  
 - Spring Boot 4.0.6
 - Swagger
 - Postman
 - MySQL

## URL servicio

 - http://localhost:8080/employees/

## Repositorio GitHub

- Código fuente: [https://github.com/AnaGonzalez671/employees](https://github.com/AnaGonzalez671/employess)

## Endpoints

 - GET /employees: Devuelve el listado de todos los empleados registrados. 
- GET /employees/{id}: Recupera el detalle de un empleado por su ID. 
- POST /employees: Permite insertar uno o varios empleados en una misma petición.
- PUT /employees/{id}: Actualiza todos o algunos de los campos de un empleado. 
- DELETE /employees/{id}: Elimina un empleado por su ID. 
- GET /employees/search?name={name}: Buscar empleados por nombre (búsqueda parcial). 

## Documentacion Swagger

 La documentacion del API en Swagge
 
 -http://localhost:8080/swagger-ui/index.html#/

 ## Coleccion Postman

 En el repositorio se incluye el archivo

 - INVEX-Employees.postman_collection.json

## 🐳 Docker Setup

Este proyecto está "dockerizado" para facilitar su despliegue y desarrollo.

### Requisitos previos
- [Docker Desktop](https://docker.com) instalado.
- Docker Compose (incluido en Docker Desktop).

### Pasos para iniciar
1. **Construir la imagen:**
  mvn clean package -> Para generar el jar, este se ejecuta en una terminal en la raiz del proyecto
  docker compose up --build   -> Para levantar el proyecto en docker  este se ejecuta en una terminal en la raiz del proyecto

La aplicación estará disponible en  `http://localhost:8080`.





