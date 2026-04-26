# Spring Boot MCP Server with Keycloak (MCP Inspector Integration)

---

## Project Overview

This project demonstrates how to build a Spring Boot-based MCP (Model Context Protocol) server and secure it using Keycloak authentication.

It also shows how to connect the MCP server with the MCP Inspector using client-based authentication (without manually generating tokens).

This implementation uses a simple setup with realm, client, and user (without role-based access control) to understand the authentication flow.

---

## What is MCP?

Model Context Protocol (MCP) enables structured communication between clients (such as MCP Inspector or AI tools) and backend services.

It allows:
- Tool execution  
- Structured API interaction  
- Standardized request and response  

---

## What is Keycloak?

Keycloak is an open-source Identity and Access Management (IAM) tool used for:

- User authentication  
- Access token generation (handled internally)  
- Securing APIs using OAuth2 and OpenID Connect  

---

## What is MCP Inspector?

MCP Inspector is a tool used to test and interact with MCP servers.

It allows:
- Connecting to MCP server  
- Authenticating via Keycloak  
- Viewing available tools  
- Sending requests  
- Debugging responses  

---

## What is Well-Known API?

The well-known endpoint is used to fetch OpenID configuration from Keycloak.

Example:

```
http://localhost:8080/realms/mcp-realm/.well-known/openid-configuration
```

It provides:
- Authorization endpoint  
- Token endpoint  
- Issuer details  

This is used automatically during authentication.

---

## Architecture

```
┌──────────────────────────────┐
│        MCP Inspector         │
└──────────────┬───────────────┘
               │ Login (Client ID)
               ▼
┌──────────────────────────────┐
│          Keycloak            │
│   (Authentication Server)    │
└──────────────┬───────────────┘
               │ Authenticated Session
               ▼
┌──────────────────────────────┐
│     Spring Boot MCP Server   │
│       (Secured APIs)         │
└──────────────────────────────┘
```

---

## How It Works

### One-line Flow

Inspector → Keycloak Login → MCP Server → Response

---

### Step-by-step Flow

1. Realm, client, and user are created in Keycloak  
2. MCP Inspector initiates connection  
3. User is redirected to Keycloak login page  
4. User enters credentials  
5. Keycloak authenticates the user  
6. User is redirected back to MCP Inspector  
7. MCP Inspector communicates with MCP server  
8. Requests are processed and responses are returned  

---

## Features

- MCP Server using Spring Boot  
- Keycloak integration for authentication  
- Client-based login flow (no manual token handling)  
- MCP Inspector integration  
- Simple authentication setup  

---

## Project Structure

```
src/main/java/

├── config/
│   └── SecurityConfig.java
│
├── controller/
│   └── McpController.java
│
├── tools/
│   └── ToolHandlers.java
│
└── McpServerApplication.java
```

---

## Tech Stack

- Java  
- Spring Boot  
- Spring Security  
- Spring AI (MCP Server)  
- Keycloak  
- OAuth2 / OpenID Connect  
- Gradle  

---

## Prerequisites

- Java 17+  
- Gradle  
- Keycloak (Docker or local)  
- Node.js (for MCP Inspector)  

---

## Installation / Setup Steps

### Step 1: Start Keycloak

```bash
docker run -p 8080:8080 quay.io/keycloak/keycloak:latest start-dev
```

---

### Step 2: Open Keycloak

```
http://localhost:8080
```

---

## Keycloak Setup

### Create Realm

1. Open Keycloak Admin Console  
2. Click "Create Realm"  
3. Enter name: `mcp-realm`  
4. Click Create  

---

### Create Client

1. Go to Clients → Create  
2. Client ID: `mcp-client`  
3. Client Type: OpenID Connect  
4. Access Type: Public  

---

### Redirect URI Configuration (Important)

#### Root URL

```
http://localhost:6274
```

#### Valid Redirect URIs

```
http://localhost:6274/*
```

---

### Explanation

- Port `6274` is used by MCP Inspector  
- After login, the user is redirected back to the Inspector  
- If redirect URI does not match, login will fail  

---

### Create User

1. Go to Users → Create  
2. Enter username  
3. Save  

Set password:

1. Go to Credentials  
2. Set password  
3. Disable temporary password  

---

## Run the Application

```bash
./gradlew bootRun
```

Server runs at:

```
http://localhost:8085
```

---

## Connect MCP Inspector

### Step 1: Run Inspector

```bash
npx @modelcontextprotocol/inspector
```

---

### Step 2: Open UI

```
http://localhost:6274
```

---

### Step 3: Configure Connection in UI

Fill the following details:

- Transport: `Streamable HTTP`  
- URL:

```
http://localhost:8085/mcp
```

---

### Step 4: Click Connect

- You will be redirected to Keycloak login page  
- Enter username and password  
- After login, you will be redirected back to MCP Inspector  

---

### Step 5: Start Using Tools

- All MCP tools will be visible  
- You can execute tools directly from UI  

---

## Use Cases

- Secure MCP server implementation  
- Authentication using Keycloak  
- API testing using MCP Inspector  
- Understanding OAuth2 login flow  

---

## Conclusion

This project demonstrates how to integrate a Spring Boot MCP server with Keycloak using client-based authentication. It shows a complete login flow using MCP Inspector without manually handling tokens, making it easier to understand secure API communication.
