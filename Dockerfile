FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY . .

RUN javac -cp "lib/*" lab4m.java DBConnection.java

CMD ["java", "-cp", ".:lib/*", "lab4m"]
