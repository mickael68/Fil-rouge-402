
FROM openjdk:17-jdk-slim AS build

WORKDIR /app

COPY src/ ./src/

RUN javac src/Main.java -d out

FROM openjdk:17-jdk-slim

WORKDIR /app

COPY --from=build /app/out ./out

CMD ["java", "-cp", "out", "Main"]
