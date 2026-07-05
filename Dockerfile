# Step 1: Build the Maven WAR file
FROM maven:3.8.5-openjdk-17 AS build
COPY . .
RUN mvn clean package -DskipTests

# Step 2: Deploy inside Tomcat Container
FROM tomcat:9.0-jdk17-openjdk
COPY --from=build /target/StudentApp1.war /usr/local/tomcat/webapps/
EXPOSE 8080
CMD ["catalina.sh", "run"]