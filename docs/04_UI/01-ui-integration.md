# UI Application Integration with crp-flowable-ui

This guide explains how to integrate the **crp-flowable-ui** library to add a web-based user interface to your Flowable application.

## Dependency Setup

Add the crp-flowable-ui dependency to your project. In this sample, it's already included in the `pom.xml`:

```xml
<dependency>
    <groupId>io.github.crystal-processes</groupId>
    <artifactId>crp-flowable-ui</artifactId>
    <version>${crp-flowable-ex.version}</version>
</dependency>
```

## Configuration

The project already includes security configuration in `src/main/java/org/crp/flowable/springboot/sample/config/SecurityConfig.java` that works with the crp-flowable-ui library. The configuration:
- Uses Flowable's native authentication as the user store
- Provides default login endpoint at POST /login
- Provides default logout endpoint at POST /logout
- Configures CORS for local development origins (localhost:5173, localhost:3000, localhost:8080)
- Disables CSRF protection for development
- Allows unauthenticated access to static assets

## Integration

The crp-flowable-ui library provides a pre-built user interface that works on top of Flowable's public REST API. No additional configuration or custom endpoints are required.

## Running the Application

Start your application:

```shell
java -jar target/crp-flowable-springboot-sample-*.jar
```

The UI will be automatically available and will use the Flowable REST API endpoints provided by the `flowable-spring-boot-starter-rest` dependency.

## Accessing the UI

Once the application is running, access the UI through the configured endpoints. The UI leverages the existing Flowable REST API that is already enabled in this project.

## Screenshots

### Login Page
![Login Page](../images/UI-login.png)

The login page authenticates users against Flowable's native authentication store.

### Start Process Page
![Start Process Page](../images/UI-startProcessPage.png)

List of available process definitions that can be started.

### Start Process Form
![Start Process Form](../images/UI-startProcess.png)

Form for initiating a new process instance.

### Task Instance List
![Task Instance List](../images/UI-taskInstance.png)

Dashboard showing all tasks assigned to the current user.

### Process Instance Details
![Process Instance Details](../images/UI-processInstanceDetails.png)

Detailed view of a running process instance with visualization.

### Completed Task
![Completed Task](../images/UI-completedTask.png)

View of completed tasks with their execution history.

## Notes

- The crp-flowable-ui library does not expose its own REST endpoints
- All UI functionality is built on top of Flowable's standard public REST API
- No additional configuration is required beyond including the dependency
