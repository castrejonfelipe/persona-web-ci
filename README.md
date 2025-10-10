# Persona Web CI

## Descripción

Este proyecto es una aplicación web monolítica desarrollada en Java 21, que se empaqueta como un archivo WAR para ser desplegado en un servidor Tomcat 10.1 o superior. Utiliza una base de datos en memoria H2 para facilitar el desarrollo y las pruebas sin necesidad de instalar una base de datos externa.

Este repositorio está configurado para demostrar un pipeline de integración continua (CI) utilizando Jenkins, que incluye las etapas de construcción, pruebas, análisis de calidad con SonarQube y publicación del artefacto en Artifactory.

---

## Requisitos Previos

Necesitas tener instaladas y configuradas las siguientes herramientas:

- Java 21 o superior
- Maven 3.8 o superior
- Docker y Docker Compose
- Jenkins (con plugins para SonarQube y Artifactory)
- Servidor Tomcat 10.1+ para despliegue manual (opcional)

---

## Cómo construir y ejecutar el proyecto localmente

### 1. Clonar el repositorio

git clone https://github.com/castrejonfelipe/persona-web-ci.git  
cd persona-web-ci

### 2. Construir el proyecto con Maven

mvn clean package

### 3. Ejecutar con Docker Compose

docker compose up --build

#### Pipeline de Integración Continua con Jenkins

El proyecto tiene configurado un Jenkinsfile que define las siguientes etapas automáticas:

- Build: Compila la aplicación con Maven.
- Test: Ejecuta las pruebas unitarias para validar que el código funciona correctamente.
- SonarQube: Analiza la calidad del código para detectar errores, vulnerabilidades y malas prácticas.
- Artifactory: Publica el archivo WAR generado en un repositorio Artifactory para su distribución y despliegue.

#### Configuración necesaria en Jenkins

Para que el pipeline funcione correctamente, debes configurar en Jenkins las siguientes credenciales y parámetros:

- Credenciales para acceder a Artifactory (artifactory-credentials-id).
- Token o usuario para SonarQube (sonar-token).

#### Base de datos en memoria H2

Esta aplicación utiliza H2, una base de datos en memoria ligera y rápida, ideal para desarrollo y pruebas, ya que no requiere configuración externa ni instalación.

La base de datos se inicializa automáticamente al iniciar la aplicación y se destruye cuando se detiene el servidor.

#### Estructura del proyecto

.  
├── Dockerfile              # Configuración para construir la imagen Docker de la aplicación  
├── Jenkinsfile             # Pipeline declarativo para Jenkins CI/CD  
├── docker-compose.yml      # Archivo para levantar servicios Docker, incluyendo Tomcat  
├── pom.xml                 # Configuración de Maven con dependencias y plugins  
└── src/                    # Código fuente Java de la aplicación

###  Evidencia en Jenkis 

 Este proyecto cuenta con integración continua y control de calidad automatizado para asegurar la estabilidad y calidad del código.

1. **Jenkins:** Se utiliza Jenkins para la construcción y pruebas automáticas del proyecto. 
   El estado actual del build se muestra a continuación.
   
    <img width="1213" height="631" alt="image" src="https://github.com/user-attachments/assets/b58793b5-0434-4f28-8ba6-1d2c7fedbd11" />


2.  **SonarQube:** La calidad del código es analizada mediante SonarQube, que verifica vulnerabilidades, bugs y la cobertura de pruebas.

    <img width="1117" height="539" alt="image" src="https://github.com/user-attachments/assets/4e6cd909-98a7-440c-b258-a94304f8cdcc" />



3. **JFrog Artifactory:**  Publica el archivo WAR generado en un repositorio Artifactory para su distribución y despliegue

   <img width="1081" height="636" alt="image" src="https://github.com/user-attachments/assets/90a70f4e-bcac-43ef-af98-42507c13c67d" />

4. **Proyecto persona-web-ci**

  <img width="1104" height="271" alt="image" src="https://github.com/user-attachments/assets/8b3aa69a-3e5c-40ae-aceb-6f092c36f3a9" />

  <img width="429" height="476" alt="image" src="https://github.com/user-attachments/assets/690275a6-d7a4-4ce0-a757-1d9b7ff16404" />



