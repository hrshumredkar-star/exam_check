

FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

COPY Pallindrome.java .

RUN javac Pallindrome.java

CMD ["java", "Pallindrome"]

