FROM openjdk:17-jdk-oraclelinux7

ENV LANG pt_BR.UTF-8
ENV LANGUAGE pt_BR:pt:en
ENV TZ America/Sao_Paulo

RUN export LANG=en_US.UTF-8; export LANGUAGE=en_US.UTF-8; export LC_COLLATE=C; export LC_CTYPE=en_US.UTF-8; yum update -y

COPY target/api-campanha-1.0.0-SNAPSHOT-runner.jar app.jar

EXPOSE 8080

ENV JAVA_OPTS="-Dquarkus.http.host=0.0.0.0 -Djava.util.logging.manager=org.jboss.logmanager.LogManager"

ENTRYPOINT ["java", "-jar", "/app.jar"]
