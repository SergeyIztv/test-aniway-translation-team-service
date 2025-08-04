FROM eclipse-temurin:23

WORKDIR /app

COPY gradlew .
COPY gradle gradle
COPY build.gradle.kts .
COPY settings.gradle.kts .
COPY src src

CMD ["java", "-jar", "build/libs/TestAniWayTranslationTeamService-0.0.1-SNAPSHOT.jar"]