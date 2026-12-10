Este ecosistema de microservicios fue desarrollado como proyecto práctico para afianzar mis conocimientos durante la certificación "Microservicios y APIs REST con Spring Boot, OAuth2 y Docker" de Udemy. El código incluye mejoras, personalizaciones y la integración de CI/CD (Jenkins y SonarQube) implementadas por mí para llevar el proyecto a un entorno más real.

_PaymentChain - Ecosistema de Microservicios_

Este repositorio contiene una arquitectura completa de microservicios desarrollada con Java 17, Spring Boot 3 y Spring Cloud, aplicando patrones de diseño modernos, seguridad con OAuth2/JWT (Keycloak) y despliegue contenerizado con Docker.

_Arquitectura del Sistema_

El proyecto está construido bajo un patrón Monorepo con Maven, dividiendo las responsabilidades en dos grandes dominios:  
Infraestructura: Config Server, Eureka Server, API Gateway, Spring Boot Admin y Keycloak Adapter.  
Dominio de Negocio: Customer, Product, Transaction.

_Tecnologías Utilizadas_


Backend: Java 17, Spring Boot 3, Spring Cloud (Eureka, Gateway, Config), Spring Data JPA.  
Seguridad: Keycloak (OAuth2 / JWT), Spring Security.  
Bases de Datos: H2.  
DevOps & CI/CD: Docker, Docker Compose, Jenkins, SonarQube, JUnit 5, Mockito.  
Documentación: Swagger / OpenAPI (Springdoc).

_Cómo ejecutar el proyecto localmente_

1. Clona el repositorio: git clone https://github.com/SusanJoven/ProyectoMicroservicios.git  
2. Asegúrate de tener Docker Desktop corriendo.  
3. En la raíz del proyecto, levanta toda la infraestructura: docker-compose up -d --build
4. Accede a los servicios:
   - Eureka Dashboard: http://localhost:8761  
   - Config Server: http://localhost:8888  
   - API Gateway: http://localhost:9090     
   - Keycloak: http://localhost:8085 (Admin: admin / admin)  
   - Spring Boot Admin: http://localhost:8062  

_Pipeline de CI/CD (Jenkins)_

El proyecto cuenta con un archivo Jenkinsfile que define un pipeline de integración y despliegue continuo con las siguientes etapas:

- Compilar y Probar: Compilación con Maven y ejecución de pruebas unitarias (JUnit y Mockito).  
- Análisis de Calidad: Análisis estático con SonarQube.  
- Construcción Docker: Generación automática de las imágenes de todos los microservicios.

_Evidencias de Calidad_

SonarQube - Quality Gate Passed: https://github.com/SusanJoven/ProyectoMicroservicios/blob/main/sonarqube.png
Jenkins - Pipeline Exitoso: https://github.com/SusanJoven/ProyectoMicroservicios/blob/main/jenkins.png

_Endpoints Principales_  

A continuación, algunos de los endpoints expuestos a través del API Gateway (requieren token de Keycloak):  
- GET /business/V2/customer/V1 - Listar clientes.  
- POST /business/V2/customer/V1 - Crear un cliente.
- GET /business/V2/customer/V1/{id} - Buscar cliente por ID.
Nota: El API Gateway está configurado con un filtro de seguridad que valida los tokens JWT contra el microservicio keycloakAdapter.


