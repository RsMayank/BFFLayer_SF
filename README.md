# BFFLayer_SF

Backend For Frontend (BFF) implementation built using Spring Boot to support a Headless Commerce storefront powered by Salesforce APIs.

## Overview

This project is a learning-focused implementation of the Backend For Frontend (BFF) pattern commonly used in modern Headless Commerce architectures.

The goal is to create a dedicated backend layer between a React storefront and Salesforce APIs, providing:

* API aggregation
* Authentication handling
* Business logic processing
* Data transformation
* Security and access control
* CMS and Commerce API integration

## Architecture

```text
React Storefront
        |
        v
Spring Boot BFF
        |
        v
Salesforce APIs
```

Current implementation:

```text
React (Vite + TypeScript)
        |
        v
Spring Boot BFF
        |
        v
Mock Product Data
```

Future implementation:

```text
React Storefront
        |
        v
Spring Boot BFF
        |
        +---- Salesforce Commerce APIs
        |
        +---- Salesforce CMS APIs
        |
        +---- OAuth / Connected App
```

---

## Tech Stack

### Frontend

* React
* TypeScript
* Vite
* React Router

### Backend

* Java 21
* Spring Boot 3
* Maven

### Future Integrations

* Salesforce Commerce APIs
* Salesforce CMS
* OAuth 2.0 Connected Apps

---

## Project Structure

```text
src/main/java/com/mstore

├── controller
│   ├── ProductController.java
│   └── TestController.java
│
├── service
│   └── ProductService.java
│
├── dto
│   └── ProductDto.java
│
├── config
│   └── CorsConfig.java
│
└── MstoreBffApplication.java
```

---

## Features Implemented

### Product API

Returns mock product data for frontend development.

Endpoint:

```http
GET /api/products
```

Example Response:

```json
[
  {
    "id": 1,
    "name": "iPhone 16 Pro",
    "price": 129999.0,
    "category": "Electronics"
  }
]
```

---

## Running the Application

### Prerequisites

* Java 21+
* Maven 3.9+
* Node.js 22+

### Start Spring Boot

```bash
mvn spring-boot:run
```

Application runs on:

```text
http://localhost:8081
```

---

### Verify Backend

```text
http://localhost:8081/api/products
```

---

## Development Roadmap

### Phase 1

* [x] Spring Boot Setup
* [x] Product DTO
* [x] Product Service
* [x] Product Controller
* [x] CORS Configuration

### Phase 2

* [ ] React Integration
* [ ] Product Listing Page (PLP)
* [ ] React Router Setup
* [ ] API Service Layer

### Phase 3

* [ ] Salesforce Connected App
* [ ] OAuth Authentication
* [ ] Access Token Management

### Phase 4

* [ ] Salesforce CMS Integration
* [ ] Dynamic Homepage Content
* [ ] Banner Management

### Phase 5

* [ ] Commerce APIs
* [ ] Product Search
* [ ] Cart APIs
* [ ] Checkout APIs
* [ ] Order APIs

---

## Learning Objectives

This repository is intended to help understand:

* Backend For Frontend (BFF) architecture
* Spring Boot fundamentals
* REST API development
* React to Backend communication
* Salesforce Headless Commerce integrations
* OAuth 2.0 authentication flows
* Enterprise application architecture

---

## Author

Mayank

GitHub:
https://github.com/RsMayank
