FROM ubuntu:26.04

RUN apt update && apt install -y openjdk-25-jdk maven curl jq
WORKDIR /var/ttt-gateway
COPY ./src /var/ttt-gateway/src
COPY pom.xml /var/ttt-gateway
RUN mvn clean package

ENTRYPOINT [ "java", "-jar", "/var/ttt-gateway/target/ttt-gateway-1.0-SNAPSHOT.jar" ]
