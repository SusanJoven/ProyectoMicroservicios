FROM eclipse-temurin:17-alpine

# Crear usuario no-root
RUN addgroup -g 1028 devopsc && adduser -D -G devopsc admin

VOLUME /tmp

# Argumentos para el build
ARG JAR_FILE
ARG APP_PORT=8080

# Copiamos el JAR
COPY ${JAR_FILE} /tmp/app.jar

# Cambiamos propietario
RUN chown -R admin:devopsc /tmp

# Usuario no-root
USER admin

# Variable de entorno para el Healthcheck
ENV PORT=${APP_PORT}

# Healthcheck dinámico usando la variable PORT
HEALTHCHECK --interval=30s --timeout=3s --start-period=40s --retries=3 \
  CMD wget -qO- http://localhost:${PORT}/actuator/health || exit 1

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /tmp/app.jar"]