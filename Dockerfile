# Compilacao sem Maven, usando apenas o JDK
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
COPY src/main/java/ ./src/main/java/
RUN mkdir -p /app/classes && find src/main/java -name '*.java' > /tmp/sources.txt && javac --add-modules jdk.httpserver -encoding UTF-8 -d /app/classes @/tmp/sources.txt

# Execucao do servidor HTTP do QuizQuest
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/classes/ ./classes/
ENV PORT=10000
EXPOSE 10000
CMD ["java", "--add-modules", "jdk.httpserver", "-cp", "classes", "com.mycompany.quizquest.QuizQuest"]
