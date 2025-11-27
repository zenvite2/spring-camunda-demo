# Simplified Camunda Demo

A simple Spring Boot application demonstrating Camunda workflow engine integration with a basic BPMN process.

## Table of Contents
- [Overview](#overview)
- [Architecture](#architecture)
- [Prerequisites](#prerequisites)
- [Setup](#setup)
  - [1. Start Camunda Platform](#1-start-camunda-platform)
  - [2. Build and Run the Application](#2-build-and-run-the-application)
- [API Endpoints](#api-endpoints)
- [Testing the Application](#testing-the-application)
- [Project Structure](#project-structure)
- [Process Flow](#process-flow)

## Overview

This demo application showcases a basic integration of Camunda workflow engine with a Spring Boot application. It includes:
- A simple BPMN process with two service tasks
- REST API endpoints to start workflows
- Job workers that process tasks
- Integration with Camunda Platform (Zeebe)

## Architecture

The application consists of:
1. **Spring Boot Application**: REST API and business logic
2. **Camunda Zeebe Broker**: Workflow engine
3. **Elasticsearch**: Data storage for Operate and Tasklist
4. **Camunda Operate**: Process monitoring UI
5. **Camunda Tasklist**: Task management UI

## Prerequisites

- Java 17+
- Maven 3.6+
- Docker and Docker Compose
- Git

## Setup

### 1. Start Camunda Platform

First, start the Camunda platform services using Docker Compose:

```bash
docker-compose up -d
```

This will start:
- Zeebe broker (workflow engine) on port 26500
- Elasticsearch for data storage
- Camunda Operate on port 9081
- Camunda Tasklist on port 9082

Wait for all services to be healthy (you can check with `docker-compose ps`).

### 2. Build and Run the Application

Build the Spring Boot application:

```bash
mvn clean install
```

Run the application:

```bash
mvn spring-boot:run
```

Or alternatively:

```bash
java -jar target/simplified-camunda-demo-0.0.1-SNAPSHOT.jar
```

The application will start on port 8080.

## API Endpoints

| Endpoint | Method | Description |
|---------|--------|-------------|
| `/` | GET | Application information |
| `/health` | GET | Health check |
| `/start` | POST | Start workflow with optional variables |
| `/start-with-message` | POST | Start workflow with a message |

Example requests:

1. Start workflow with variables:
```bash
curl -X POST http://localhost:8080/api/workflow/start \
  -H "Content-Type: application/json" \
  -d '{"name": "John", "age": 30}'
```

2. Start workflow with message:
```bash
curl -X POST http://localhost:8080/api/workflow/start-with-message \
  -H "Content-Type: application/json" \
  -d '{"message": "Hello Camunda!"}'
```

3. Health check:
```bash
curl http://localhost:8080/api/workflow/health
```

## Testing the Application

1. Ensure all services are running:
   ```bash
   docker-compose ps
   ```

2. Start a workflow using the API:
   ```bash
   curl -X POST http://localhost:8080/api/workflow/start \
     -H "Content-Type: application/json"
   ```

3. Monitor the process in Camunda Operate:
   - Open http://localhost:9081 in your browser
   - Login (default credentials are usually admin/admin)
   - Check the process instances

4. View tasks in Camunda Tasklist:
   - Open http://localhost:9082 in your browser
   - Login (default credentials are usually admin/admin)

## Project Structure

```
src/main/java/com/demo/
├── SimplifiedCamundaDemoApplication.java  # Main application class
├── config/
│   └── CamundaConfiguration.java          # Camunda client configuration
├── controller/
│   └── SimpleWorkflowController.java      # REST API endpoints
├── service/
│   └── SimpleCamundaService.java          # Business logic
└── worker/
    └── SimpleWorkers.java                 # Job workers
```

## Process Flow

The demo process (`simple-demo-process.bpmn`) consists of:
1. **Start Event**: Beginning of the process
2. **Start Process Task**: Service task handled by `start-process` worker
3. **Complete Process Task**: Service task handled by `complete-process` worker
4. **End Event**: Completion of the process

Each service task is implemented as a job worker that processes the task and returns updated variables.

## Troubleshooting

- If the application fails to connect to Zeebe, ensure the Docker containers are running:
  ```bash
  docker-compose ps
  ```

- Check application logs for any errors:
  ```bash
  docker-compose logs zeebe
  ```

- If you need to restart the services:
  ```bash
  docker-compose down
  docker-compose up -d
  ```