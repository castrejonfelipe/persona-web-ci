Persona Web CI (WAR) - Demo

Proyecto: persona-web-ci
Empaquetado: WAR (deploy en Tomcat 10.1+)
Base de datos: H2 en memoria

Instrucciones rápidas:

- Build: mvn clean package
- Ejecutar con Docker Compose: docker compose up --build
- Jenkins: configurar credenciales: artifactory-credentials-id, sonar-token, tomcat-credentials (username/password)
