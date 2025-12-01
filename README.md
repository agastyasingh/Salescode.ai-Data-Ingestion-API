# 🏦 Authentication & Data Streaming | Salescode.ai - Spring Boot Backend

A secure service layer application built with **Spring Boot 3.x** for custom JWT based authentication methods and data streaming from Salescode.ai DMS software for external company integrations.

---
## 🚀 **Project Overview**

The **Authentication & Data Streaming Layer** is built with **Spring Boot**, following a modular and scalable architecture.  
It is designed to handle:

- Automated workflow execution  
- API-driven automation tasks  
- Secure backend endpoints  
- Integration with internal tools and external systems  

This service acts as the gateway to access DMS software for external company integrations.

---
### Build & Development Tools
| Tool | Version | Purpose |
|------|---------|---------|
| **Maven** | 3.9+ | Dependency management |
| **Lombok** | 1.18.30 | Boilerplate code reduction |
| **Java** | 17+ | Programming language |
| **Docker** | 24.x | Containerization |

---

### 🔐 **1. Advanced Authentication & Authorization**

#### Custom Authentication with publicKey and encryption methods


**Benefits:**
- ✅ Eliminates password management risks
- ✅ Seamless integration without worrying about login and fetching tokens repeatdly
- ✅ Automatic user provisioning 

---

## 🏗️ Architecture

### High-Level Architecture

### Layered Architecture

### Package Structure


---

## 🚀 Getting Started

### Prerequisites

- **Java 17** or higher ([Download](https://www.oracle.com/java/technologies/downloads/))
- **Maven 3.9+** ([Download](https://maven.apache.org/download.cgi))
- **Git** ([Download](https://git-scm.com/downloads))

### Installation

#### 1. Clone the Repository

#### 2. Configure custom API url's

#### 3. Configure Application Properties

Edit `src/main/resources/application.properties`:

#### 4. Build and Run
- mvn clean install
- mvn spring-boot:run

The application will start on `http://localhost:8080/` with four accessible endpoints:
#### GET: 'http://localhost:8080/get/GetOrderByNumber'  
### GET: 'http://localhost:8080/get/GetPrimaryOrders'  
### POST: 'http://localhost:8080/post/OrderStatusUpdate' 
### Swagger UI: 'http://localhost:8080/swagger-ui/index.html#/' 

#### 5. Package as jar
- mvn clean package

---
