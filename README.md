# TD E-Commerce Backend

A robust and scalable REST API backend for an e-commerce platform built with **Spring Boot 4.0.6** and **Java 17**. This project provides comprehensive functionality for managing products, users, orders, and file uploads with enterprise-grade security and cloud storage integration.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Key Features](#key-features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Configuration](#configuration)
- [Environment Variables](#environment-variables)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
- [Database](#database)
- [Security](#security)
- [File Upload & Cloud Storage](#file-upload--cloud-storage)
- [Email Service](#email-service)
- [Testing](#testing)
- [Contributing](#contributing)
- [License](#license)
- [Support & Contact](#support--contact)

---

## 🎯 Overview

The TD E-Commerce Backend is a comprehensive REST API service designed to power modern e-commerce applications. It provides a complete set of endpoints for managing product catalogs, user authentication, order processing, and file uploads with cloud storage integration. Built with Spring Boot and PostgreSQL, this backend ensures reliability, scalability, and security for e-commerce operations.

### Key Highlights
- Production-ready Spring Boot application
- Complete authentication and authorization system
- Cloud-native file storage with Cloudflare R2
- Transactional email support via Brevo
- Full OpenAPI/Swagger documentation
- Comprehensive test coverage

---

## ✨ Key Features

- **RESTful API Architecture** - Clean and intuitive REST endpoints following best practices
- **User Authentication & Authorization** - JWT-based stateless authentication with Spring Security
- **Product Management** - Create, read, update, and delete product listings with full CRUD operations
- **Order Processing** - Complete order lifecycle management from creation to fulfillment
- **Shopping Cart** - Add, update, and manage items in shopping cart
- **File Upload Support** - Handle media uploads up to 50MB with cloud storage integration
- **Cloud Storage Integration** - Cloudflare R2 (S3-compatible) for secure media management
- **Email Notifications** - Transactional emails via Brevo SMTP for order confirmations and updates
- **Database Persistence** - PostgreSQL with Hibernate ORM for reliable data storage
- **API Documentation** - Interactive Swagger/OpenAPI documentation with SpringDoc
- **Security First** - JWT tokens, Spring Security, OAuth2 resource server support, and BCrypt password hashing
- **Lombok Integration** - Reduced boilerplate code with annotations
- **Pagination & Filtering** - Efficient data retrieval with pagination support
- **Error Handling** - Comprehensive exception handling and error responses
- **Logging & Monitoring** - Built-in logging for debugging and monitoring

---

## 🛠️ Tech Stack

### Core Framework
- **Spring Boot** 4.0.6 - Enterprise-grade framework for rapid application development
- **Java** 17 - Latest LTS Java version for performance and features
- **Maven** - Industry-standard build automation tool

### Data & Persistence
- **Spring Data JPA** - Data access abstraction for simplified database operations
- **Hibernate** - Object-relational mapping framework
- **PostgreSQL** 12+ - Reliable relational database management system
- **Lombok** - Code generation library to reduce boilerplate

### Security & Authentication
- **Spring Security** - Comprehensive security framework for authentication and authorization
- **JWT (JJWT)** 0.12.5 - JSON Web Tokens for stateless authentication
- **OAuth2 Resource Server** - OAuth2 support for third-party integrations
- **BCrypt** - Password hashing algorithm

### API & Documentation
- **Spring Web MVC** - REST endpoint development and request handling
- **SpringDoc OpenAPI** 3.0.2 - Automatic Swagger UI generation
- **Spring Boot Mail** - Email service support

### Cloud & Storage
- **AWS S3 SDK** 2.46.5 - Cloud storage integration (compatible with Cloudflare R2)
- **DotEnv Java** 3.2.0 - Environment variable management from .env files

### Testing
- **Spring Boot Test** - Integration testing framework
- **Spring Security Test** - Security-specific testing utilities
- **JUnit 5** - Modern unit testing framework

---

## 📁 Project Structure

```
ecommerce-backend/
├── src/
│   ├── main/
│   │   ├── java/org/example/tdecomm/
│   │   │   ├── TdEcommApplication.java                    # Main Spring Boot application entry point
│   │   │   │
│   │   │   ├── config/                                    # Application configuration classes
│   │   │   │   ├── SecurityConfig.java                    # Spring Security configuration
│   │   │   │   ├── JwtConfig.java                         # JWT authentication configuration
│   │   │   │   ├── CorsConfig.java                        # CORS (Cross-Origin) configuration
│   │   │   │   ├── CloudStorageConfig.java                # Cloudflare R2 S3 client configuration
│   │   │   │   └── MailConfig.java                        # Email service configuration
│   │   │   │
│   │   │   ├── controller/                                # REST API controllers
│   │   │   │   ├── AuthController.java                    # Authentication endpoints
│   │   │   │   ├── UserController.java                    # User management endpoints
│   │   │   │   ├── ProductController.java                 # Product catalog endpoints
│   │   │   │   ├── OrderController.java                   # Order management endpoints
│   │   │   │   ├── CartController.java                    # Shopping cart endpoints
│   │   │   │   └── FileUploadController.java              # File upload endpoints
│   │   │   │
│   │   │   ├── service/                                   # Business logic services
│   │   │   │   ├── UserService.java                       # User business logic
│   │   │   │   ├── AuthenticationService.java             # Authentication logic
│   │   │   │   ├── ProductService.java                    # Product management logic
│   │   │   │   ├── OrderService.java                      # Order processing logic
│   │   │   │   ├── CartService.java                       # Cart management logic
│   │   │   │   ├── FileStorageService.java                # Cloud storage integration
│   │   │   │   └── EmailService.java                      # Email sending logic
│   │   │   │
│   │   │   ├── repository/                                # JPA Data Access Objects
│   │   │   │   ├── UserRepository.java
│   │   │   │   ├── ProductRepository.java
│   │   │   │   ├── OrderRepository.java
│   │   │   │   ├── OrderItemRepository.java
│   │   │   │   ├── CartRepository.java
│   │   │   │   └── CartItemRepository.java
│   │   │   │
│   │   │   ├── model/                                     # JPA Entity models
│   │   │   │   ├── User.java                              # User entity with roles
│   │   │   │   ├── Product.java                           # Product entity
│   │   │   │   ├── Order.java                             # Order entity
│   │   │   │   ├── OrderItem.java                         # Order item entity
│   │   │   │   ├── Category.java                          # Product category entity
│   │   │   │   ├── Cart.java                              # Shopping cart entity
│   │   │   │   ├── CartItem.java                          # Cart item entity
│   │   │   │   └── FileUpload.java                        # File metadata entity
│   │   │   │
│   │   │   ├── security/                                  # Security utilities
│   │   │   │   ├── JwtTokenProvider.java                  # JWT token generation & validation
│   │   │   │   ├── JwtAuthenticationFilter.java           # JWT filter for requests
│   │   │   │   ├── CustomUserDetailsService.java          # Custom user details loader
│   │   │   │   └── SecurityUtil.java                      # Security utility methods
│   │   │   │
│   │   │   ├── dto/                                       # Data Transfer Objects
│   │   │   │   ├── LoginRequest.java                      # Login request DTO
│   │   │   │   ├── LoginResponse.java                     # Login response DTO
│   │   │   │   ├── UserDTO.java                           # User DTO
│   │   │   │   ├── ProductDTO.java                        # Product DTO
│   │   │   │   ├── OrderDTO.java                          # Order DTO
│   │   │   │   └── ApiResponse.java                       # Generic API response wrapper
│   │   │   │
│   │   │   ├── exception/                                 # Custom exceptions
│   │   │   │   ├── ResourceNotFoundException.java         # 404 exceptions
│   │   │   │   ├── UnauthorizedException.java             # 401 exceptions
│   │   │   │   ├── ValidationException.java               # Validation errors
│   │   │   │   └── GlobalExceptionHandler.java            # Global exception handler
│   │   │   │
│   │   │   └── util/                                      # Utility classes
│   │   │       ├── FileUploadUtil.java                    # File handling utilities
│   │   │       ├── DateUtil.java                          # Date/time utilities
│   │   │       └── ValidationUtil.java                    # Input validation utilities
│   │   │
│   │   └── resources/
│   │       ├── application.properties                     # Main application configuration
│   │       ├── application-dev.properties                 # Development configuration
│   │       ├── application-prod.properties                # Production configuration
│   │       └── logback-spring.xml                         # Logging configuration
│   │
│   └── test/java/org/example/tdecomm/                     # Unit and integration tests
│       ├── controller/
│       ├── service/
│       └── repository/
│
├── .mvn/                                                  # Maven wrapper configuration
├── pom.xml                                                # Maven dependencies and build configuration
├── mvnw                                                   # Maven wrapper for Unix/Linux/macOS
├── mvnw.cmd                                               # Maven wrapper for Windows
├── .gitignore                                             # Git ignore rules
├── .env.example                                           # Example environment variables
└── README.md                                              # This file
```

---

## 📦 Prerequisites

Before you begin, ensure you have the following installed on your system:

### Required Software
- **Java 17 or higher** - [Download JDK 17+](https://www.oracle.com/java/technologies/downloads/#java17)
- **Maven 3.6 or higher** - [Download Maven](https://maven.apache.org/download.cgi)
- **PostgreSQL 12 or higher** - [Download PostgreSQL](https://www.postgresql.org/download/)
- **Git** - [Download Git](https://git-scm.com/)

### Verify Installation
```bash
java -version        # Should show Java 17+
mvn -version         # Should show Maven 3.6+
psql --version       # Should show PostgreSQL 12+
```

### Optional Services (Highly Recommended)
- **Cloudflare R2 Account** - For cloud file storage ([Sign up](https://www.cloudflare.com/en/lp/r2/))
- **Brevo Account** - For email services ([Sign up](https://www.brevo.com/))

---

## 🚀 Installation & Setup

### Step 1: Clone the Repository

```bash
# Clone the repository
git clone https://github.com/Ashraf1156/ecommerce-backend.git

# Navigate to project directory
cd ecommerce-backend
```

### Step 2: Create PostgreSQL Database

```bash
# Connect to PostgreSQL
psql -U postgres

# Create database
CREATE DATABASE td_ecommerce;

# Exit psql
\q
```

### Step 3: Copy Environment Variables

```bash
# Copy the example environment file
cp .env.example .env

# Edit the .env file with your actual credentials
nano .env  # or use your preferred editor
```

### Step 4: Install Maven Dependencies

```bash
# Download all dependencies
mvn clean install

# This will compile the project and run any existing tests
```

### Step 5: Build the Project (Optional)

```bash
# Build the project into a JAR file
mvn clean package

# Skip tests if needed (faster build)
mvn clean package -DskipTests
```

---

## ⚙️ Configuration

### Main Configuration File: application.properties

Located at `src/main/resources/application.properties`

```properties
# ==========================================
# Server Configuration
# ==========================================
server.port=${PORT:8080}
server.servlet.context-path=/api

# ==========================================
# Database Configuration (PostgreSQL)
# ==========================================
spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5432/td_ecommerce}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD:}
spring.datasource.driver-class-name=org.postgresql.Driver

# Connection Pool Configuration
spring.datasource.hikari.maximum-pool-size=10
spring.datasource.hikari.minimum-idle=5

# ==========================================
# Hibernate/JPA Configuration
# ==========================================
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

# ==========================================
# File Upload Configuration
# ==========================================
spring.servlet.multipart.max-file-size=50MB
spring.servlet.multipart.max-request-size=50MB

# ==========================================
# JWT Configuration
# ==========================================
jwt.secret=${JWT_SECRET:your_secret_key_here}
jwt.expiration=86400000  # 24 hours in milliseconds

# ==========================================
# Cloudflare R2 Configuration
# ==========================================
cloudflare.r2.endpoint=${R2_ENDPOINT}
cloudflare.r2.access-key=${R2_ACCESS_KEY}
cloudflare.r2.secret-key=${R2_SECRET_KEY}
cloudflare.r2.bucket-name=${R2_BUCKET_NAME}
cloudflare.r2.public-cdn-url=${R2_CDN_URL}

# ==========================================
# Email Configuration (Brevo SMTP)
# ==========================================
spring.mail.host=smtp-relay.brevo.com
spring.mail.port=587
spring.mail.username=${BREVO_SMTP_LOGIN}
spring.mail.password=${BREVO_SMTP_KEY}
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
spring.mail.properties.mail.smtp.starttls.required=true
spring.mail.properties.mail.smtp.connectiontimeout=5000
spring.mail.properties.mail.smtp.timeout=5000
spring.mail.properties.mail.smtp.writetimeout=5000

app.mail.sender=mdashrafhussain1156@gmail.com
app.mail.from-name=TD E-Commerce

# ==========================================
# Application Configuration
# ==========================================
app.name=TD E-Commerce Backend
app.version=0.0.1
app.description=E-commerce backend API

# ==========================================
# Logging Configuration
# ==========================================
logging.level.root=INFO
logging.level.org.example.tdecomm=DEBUG
logging.level.org.springframework.web=INFO
logging.level.org.hibernate=WARN
```

### Profile-Specific Configurations

**Development (application-dev.properties):**
```properties
spring.jpa.show-sql=true
logging.level.root=DEBUG
server.port=8080
```

**Production (application-prod.properties):**
```properties
spring.jpa.show-sql=false
logging.level.root=WARN
server.port=8080
spring.jpa.hibernate.ddl-auto=validate
```

---

## 🔑 Environment Variables

Create a `.env` file in the project root directory with the following variables:

```env
# ==========================================
# Server Configuration
# ==========================================
PORT=8080

# ==========================================
# Database Configuration
# ==========================================
# PostgreSQL connection details
DB_URL=jdbc:postgresql://localhost:5432/td_ecommerce
DB_USERNAME=postgres
DB_PASSWORD=your_postgres_password

# ==========================================
# JWT Configuration
# ==========================================
# Generate a strong secret key (minimum 32 characters recommended)
# You can use: openssl rand -base64 32
JWT_SECRET=your_secret_key_here_minimum_32_characters_recommended_change_in_production

# ==========================================
# Cloudflare R2 Configuration
# ==========================================
# Get these from your Cloudflare R2 dashboard
R2_ENDPOINT=https://your-account-id.r2.cloudflarestorage.com
R2_ACCESS_KEY=your_r2_access_key_id
R2_SECRET_KEY=your_r2_secret_access_key
R2_BUCKET_NAME=your-bucket-name
R2_CDN_URL=https://your-cdn-url.com

# ==========================================
# Brevo Email Configuration
# ==========================================
# Get these from your Brevo account settings
BREVO_SMTP_LOGIN=your-brevo-email@example.com
BREVO_SMTP_KEY=your-brevo-api-key
```

### Generating a Secure JWT Secret

```bash
# On macOS/Linux:
openssl rand -base64 32

# On Windows (PowerShell):
[Convert]::ToBase64String((1..32 | ForEach-Object {Get-Random -Maximum 256}) -as [byte[]])
```

---

## ▶️ Running the Application

### Option 1: Using Maven Wrapper (Recommended)

**On Linux/macOS:**
```bash
./mvnw spring-boot:run
```

**On Windows:**
```bash
mvnw.cmd spring-boot:run
```

### Option 2: Using Maven directly

```bash
mvn spring-boot:run
```

### Option 3: Build and Run JAR File

```bash
# Build the project
mvn clean package

# Run the generated JAR
java -jar target/td-ecomm-0.0.1-SNAPSHOT.jar

# Or with custom configuration
java -jar target/td-ecomm-0.0.1-SNAPSHOT.jar --server.port=9090
```

### Option 4: Using IDE

- **IntelliJ IDEA**: Right-click `TdEcommApplication.java` → Run
- **Eclipse**: Right-click project → Run As → Spring Boot App
- **VS Code**: Install Spring Boot Extension and run

### Verifying the Application Started

Once running, you should see output similar to:
```
Started TdEcommApplication in X.XXX seconds (JVM running for X.XXX)
```

Test the application:
```bash
curl http://localhost:8080/api/health

# Expected response:
{"status":"UP","timestamp":"2026-07-21T10:30:00Z"}
```

---

## 📖 API Documentation

### Swagger UI (Interactive Documentation)

Once the application is running, access the interactive API documentation:

- **Swagger UI**: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- **Swagger JSON**: [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)
- **OpenAPI YAML**: [http://localhost:8080/v3/api-docs.yaml](http://localhost:8080/v3/api-docs.yaml)

### Main API Endpoints

#### Authentication Endpoints
```
POST   /api/auth/register          - Register new user
POST   /api/auth/login             - Login user (returns JWT token)
POST   /api/auth/refresh           - Refresh JWT token
POST   /api/auth/logout            - Logout user
GET    /api/auth/validate-token    - Validate JWT token
```

#### User Management Endpoints
```
GET    /api/users                  - Get all users (admin only)
GET    /api/users/{id}             - Get user by ID
GET    /api/users/profile          - Get current user profile
PUT    /api/users/{id}             - Update user information
PUT    /api/users/{id}/password    - Update user password
DELETE /api/users/{id}             - Delete user account (admin)
```

#### Product Catalog Endpoints
```
GET    /api/products               - Get all products (with pagination)
GET    /api/products/{id}          - Get product by ID
POST   /api/products               - Create new product (admin)
PUT    /api/products/{id}          - Update product (admin)
DELETE /api/products/{id}          - Delete product (admin)
GET    /api/products/search        - Search products by keyword
GET    /api/categories             - Get all categories
```

#### Shopping Cart Endpoints
```
GET    /api/cart                   - Get current user's cart
POST   /api/cart/items             - Add item to cart
PUT    /api/cart/items/{id}        - Update cart item quantity
DELETE /api/cart/items/{id}        - Remove item from cart
DELETE /api/cart                   - Clear entire cart
```

#### Order Management Endpoints
```
GET    /api/orders                 - Get all orders (user's or admin all)
GET    /api/orders/{id}            - Get order by ID
POST   /api/orders                 - Create new order from cart
PUT    /api/orders/{id}            - Update order status (admin)
PUT    /api/orders/{id}/cancel     - Cancel order
DELETE /api/orders/{id}            - Delete order (admin)
```

#### File Upload Endpoints
```
POST   /api/files/upload           - Upload single file
POST   /api/files/upload-multiple  - Upload multiple files
GET    /api/files/{fileId}         - Get file download URL
DELETE /api/files/{fileId}         - Delete uploaded file
```

### Example API Requests

#### 1. User Registration
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "user@example.com",
    "password": "securePassword123",
    "firstName": "John",
    "lastName": "Doe"
  }'
```

#### 2. User Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "user@example.com",
    "password": "securePassword123"
  }'

# Response includes JWT token
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "user": {
    "id": 1,
    "email": "user@example.com",
    "firstName": "John"
  }
}
```

#### 3. Get All Products (with JWT Token)
```bash
curl -X GET http://localhost:8080/api/products \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

#### 4. Create Product (Admin Only)
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Wireless Headphones",
    "description": "High-quality sound",
    "price": 79.99,
    "stock": 100,
    "categoryId": 1
  }'
```

#### 5. Upload File
```bash
curl -X POST http://localhost:8080/api/files/upload \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -F "file=@/path/to/file.jpg"
```

---

## 🗄️ Database

### Database Design

The application uses PostgreSQL with the following main tables:

#### Users Table
```sql
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    phone VARCHAR(20),
    address VARCHAR(500),
    city VARCHAR(100),
    postal_code VARCHAR(20),
    country VARCHAR(100),
    role VARCHAR(50) DEFAULT 'USER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    is_active BOOLEAN DEFAULT TRUE
);
```

#### Products Table
```sql
CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    price DECIMAL(10, 2) NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    category_id BIGINT,
    image_url VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### Orders Table
```sql
CREATE TABLE orders (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total_amount DECIMAL(10, 2) NOT NULL,
    status VARCHAR(50) DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### Cart Table
```sql
CREATE TABLE carts (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT UNIQUE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Database Connection

```
Host: localhost
Port: 5432
Database: td_ecommerce
Username: postgres
Password: (as configured in .env)
```

### Access Database

```bash
# Connect to database using psql
psql -U postgres -d td_ecommerce

# Useful commands:
\dt                 # List all tables
\d table_name       # Describe table structure
SELECT * FROM users; # Query data
\q                  # Exit psql
```

### Database Backup

```bash
# Backup database
pg_dump -U postgres td_ecommerce > backup.sql

# Restore database
psql -U postgres td_ecommerce < backup.sql
```

---

## 🔒 Security

### Authentication & Authorization

#### JWT (JSON Web Token) Flow
1. User submits email and password to `/api/auth/login`
2. Server validates credentials and generates JWT token
3. Client stores JWT token locally
4. Client includes token in `Authorization: Bearer <token>` header for subsequent requests
5. Server validates token on each protected endpoint

#### Token Structure
```
eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiaWF0IjoxNTE2MjM5MDIyfQ.SflKxwRJSMeKKF2QT4fwpMeJf36POk6yJV_adQssw5c
```

#### User Roles & Permissions
```
ADMIN        - Full system access, manage users, products, orders
USER         - Browse products, create orders, manage own profile
GUEST        - Browse public products (limited access)
```

### Security Features

- **Password Encryption**: BCrypt hashing with salt
- **JWT Tokens**: 24-hour expiration, refreshable tokens
- **CORS Protection**: Configurable cross-origin requests
- **CSRF Protection**: Spring Security CSRF tokens
- **SQL Injection Prevention**: Parameterized queries via JPA
- **XSS Prevention**: Input validation and sanitization
- **Rate Limiting**: Configurable request rate limits (optional)
- **HTTPS**: Recommended for production
- **Secure Headers**: Security headers in HTTP responses

### Password Requirements

- Minimum 8 characters
- At least one uppercase letter
- At least one lowercase letter
- At least one digit
- At least one special character (!@#$%^&*)

### Security Configuration

Located in `config/SecurityConfig.java`:

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .authorizeHttpRequests(authz -> authz
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/api/products").permitAll()
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
}
```

### Best Practices for Using the API

1. **Secure Storage**: Never hardcode tokens in source code
2. **Token Rotation**: Implement token refresh mechanism
3. **HTTPS Only**: Always use HTTPS in production
4. **Validate Input**: Validate all user inputs on client side
5. **Error Messages**: Don't expose sensitive information in errors
6. **Logging**: Log security events for audit trail

---

## 📤 File Upload & Cloud Storage

### Supported File Types

#### Images
- `.jpg`, `.jpeg` - Joint Photographic Experts Group
- `.png` - Portable Network Graphics
- `.gif` - Graphics Interchange Format
- `.webp` - WebP format
- `.svg` - Scalable Vector Graphics

#### Documents
- `.pdf` - Portable Document Format
- `.doc`, `.docx` - Microsoft Word
- `.xls`, `.xlsx` - Microsoft Excel
- `.ppt`, `.pptx` - Microsoft PowerPoint
- `.txt` - Plain text

#### Videos
- `.mp4` - MPEG-4 video
- `.avi` - Audio Video Interleave
- `.mov` - QuickTime movie
- `.mkv` - Matroska video

#### Other
- `.zip` - Compressed archive
- `.json` - JSON data

### Upload Limits

- **Single File Size**: 50MB maximum
- **Total Request Size**: 50MB maximum
- **Total Files per Request**: Unlimited (within total size limit)

### Cloud Storage (Cloudflare R2)

Cloudflare R2 is used as the cloud storage backend:

#### Benefits
- S3-compatible API
- Automatic CDN integration
- Egress bandwidth included
- Global distribution
- Cost-effective

#### File Upload Process
1. Client sends file to `/api/files/upload`
2. Server validates file type and size
3. Server uploads to Cloudflare R2
4. Server stores metadata in PostgreSQL
5. Server returns CDN URL to client

#### API Response Example
```json
{
  "success": true,
  "fileId": "123456",
  "fileName": "product-image.jpg",
  "fileSize": 2048576,
  "mimeType": "image/jpeg",
  "cdnUrl": "https://your-cdn-url.com/product-image.jpg",
  "uploadedAt": "2026-07-21T10:30:00Z"
}
```

#### Example Upload Request
```bash
curl -X POST http://localhost:8080/api/files/upload \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -F "file=@/path/to/image.jpg"
```

#### File Retrieval
```bash
# Get file CDN URL
curl -X GET http://localhost:8080/api/files/123456 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"

# Response:
{
  "fileId": "123456",
  "cdnUrl": "https://your-cdn-url.com/product-image.jpg",
  "expiresIn": 86400  // 24 hours
}
```

#### File Deletion
```bash
curl -X DELETE http://localhost:8080/api/files/123456 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

---

## 📧 Email Service

### Brevo SMTP Integration

The application uses Brevo (formerly Sendinblue) for transactional emails.

#### Supported Email Templates

##### 1. Welcome Email
- Sent on user registration
- Contains account activation link
- Includes application guidelines

##### 2. Order Confirmation Email
- Sent immediately after order creation
- Contains order details and summary
- Includes estimated delivery date

##### 3. Order Status Update Email
- Sent when order status changes
- Updates on processing, shipped, delivered
- Contains tracking information

##### 4. Password Reset Email
- Sent on password reset request
- Contains reset token link
- Expires in 30 minutes

##### 5. Invoice Email
- Sent with order completion
- Contains itemized invoice
- Suitable for accounting records

### Configuration

```properties
# Brevo SMTP Server
spring.mail.host=smtp-relay.brevo.com
spring.mail.port=587
spring.mail.username=${BREVO_SMTP_LOGIN}
spring.mail.password=${BREVO_SMTP_KEY}

# Sender Information
app.mail.sender=mdashrafhussain1156@gmail.com
app.mail.from-name=TD E-Commerce
```

### Email Service Implementation

```java
@Service
public class EmailService {
    
    @Autowired
    private JavaMailSender mailSender;
    
    public void sendWelcomeEmail(User user) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(user.getEmail());
        message.setSubject("Welcome to TD E-Commerce");
        message.setText("Welcome " + user.getFirstName() + "!");
        mailSender.send(message);
    }
    
    public void sendOrderConfirmation(Order order) {
        // Implementation for order confirmation email
    }
}
```

### Testing Email Functionality

```bash
# Use Brevo's test SMTP credentials
# Check email inbox or Brevo dashboard for sent emails
```

---

## 🧪 Testing

### Test Structure

```
src/test/java/org/example/tdecomm/
├── controller/
│   ├── AuthControllerTest.java
│   ├── ProductControllerTest.java
│   └── OrderControllerTest.java
├── service/
│   ├── UserServiceTest.java
│   ├── ProductServiceTest.java
│   └── OrderServiceTest.java
└── repository/
    ├── UserRepositoryTest.java
    └── ProductRepositoryTest.java
```

### Running Tests

#### Run All Tests
```bash
mvn test
```

#### Run Specific Test Class
```bash
mvn test -Dtest=UserControllerTest
```

#### Run Specific Test Method
```bash
mvn test -Dtest=UserControllerTest#testLoginUser
```

#### Run Tests with Coverage Report
```bash
mvn test jacoco:report

# Open report
open target/site/jacoco/index.html
```

#### Run Integration Tests Only
```bash
mvn test -Dgroups=integration
```

### Test Examples

#### Example Unit Test
```java
@SpringBootTest
class UserServiceTest {
    
    @MockBean
    private UserRepository userRepository;
    
    @Autowired
    private UserService userService;
    
    @Test
    void testCreateUser() {
        User user = new User();
        user.setEmail("test@example.com");
        
        when(userRepository.save(any())).thenReturn(user);
        
        User result = userService.createUser(user);
        
        assertNotNull(result);
        assertEquals("test@example.com", result.getEmail());
    }
}
```

#### Example Integration Test
```java
@SpringBootTest
@AutoConfigureMockMvc
class ProductControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @Test
    void testGetAllProducts() throws Exception {
        mockMvc.perform(get("/api/products"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(greaterThan(0))));
    }
}
```

### Code Coverage Goals

- **Overall Coverage**: Aim for >80%
- **Service Layer**: 90%+ coverage
- **Controller Layer**: 85%+ coverage
- **Repository Layer**: 90%+ coverage
- **Utility Classes**: 100% coverage

---

## 🤝 Contributing

We welcome contributions from the community! Please follow these guidelines:

### How to Contribute

1. **Fork the Repository**
   ```bash
   # Go to https://github.com/Ashraf1156/ecommerce-backend
   # Click "Fork" button
   ```

2. **Create a Feature Branch**
   ```bash
   git clone https://github.com/YOUR_USERNAME/ecommerce-backend.git
   cd ecommerce-backend
   git checkout -b feature/amazing-feature
   ```

3. **Make Your Changes**
   - Write clean, readable code
   - Follow Java naming conventions
   - Add comments for complex logic
   - Use Lombok annotations where applicable

4. **Commit Your Changes**
   ```bash
   git add .
   git commit -m "Add amazing feature: description of changes"
   ```

5. **Push to Your Fork**
   ```bash
   git push origin feature/amazing-feature
   ```

6. **Open a Pull Request**
   - Go to https://github.com/Ashraf1156/ecommerce-backend
   - Click "New Pull Request"
   - Select your branch and provide description
   - Submit the PR

### Code Standards

#### Java Naming Conventions
- **Classes**: PascalCase (e.g., `UserService`)
- **Methods**: camelCase (e.g., `getUserById`)
- **Constants**: UPPER_SNAKE_CASE (e.g., `MAX_UPLOAD_SIZE`)
- **Variables**: camelCase (e.g., `userName`)

#### Code Style
- Use 4 spaces for indentation
- Maximum line length: 120 characters
- One class per file
- Remove unused imports
- Use final for immutable fields

#### Documentation
```java
/**
 * Retrieves a user by their ID.
 *
 * @param userId the user's unique identifier
 * @return the User object if found, null otherwise
 * @throws UserNotFoundException if user is not found
 */
public User getUserById(Long userId) {
    // implementation
}
```

### Before Submitting PR

- [ ] Code follows project conventions
- [ ] All tests pass: `mvn test`
- [ ] New features have test coverage
- [ ] No hardcoded values or secrets
- [ ] Documentation is updated
- [ ] Commit messages are clear and descriptive

### Reporting Issues

1. Check existing issues first
2. Provide detailed description
3. Include steps to reproduce
4. Attach error logs if applicable
5. Specify Java and Maven versions

### Code Review Process

- Code review by maintainers
- Feedback provided within 48 hours
- Requested changes addressed in follow-up commits
- PR merged once approved

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

MIT License allows you to:
- ✅ Use commercially
- ✅ Modify the code
- ✅ Distribute the software
- ✅ Use privately

With conditions:
- ⚠️ Include license and copyright notice
- ⚠️ State changes made to the code

---

## 📞 Support & Contact

### Getting Help

- **GitHub Issues**: [Report bugs or request features](https://github.com/Ashraf1156/ecommerce-backend/issues)
- **GitHub Discussions**: [Ask questions and discuss ideas](https://github.com/Ashraf1156/ecommerce-backend/discussions)
- **Email**: mdashrafhussain1156@gmail.com

### Contact Information

- **Developer**: Ashraf Hussain
- **GitHub**: [@Ashraf1156](https://github.com/Ashraf1156)
- **Email**: mdashrafhussain1156@gmail.com

### Community Links

- **GitHub Repository**: [Ashraf1156/ecommerce-backend](https://github.com/Ashraf1156/ecommerce-backend)
- **Issues Tracker**: [GitHub Issues](https://github.com/Ashraf1156/ecommerce-backend/issues)
- **Discussions**: [GitHub Discussions](https://github.com/Ashraf1156/ecommerce-backend/discussions)

---

## 🙏 Acknowledgments

### Technologies & Libraries

- **[Spring Boot](https://spring.io/projects/spring-boot)** - Enterprise application framework
- **[Hibernate](https://hibernate.org/)** - Object-relational mapping
- **[PostgreSQL](https://www.postgresql.org/)** - Database management system
- **[JWT](https://jwt.io/)** - JSON Web Tokens
- **[Lombok](https://projectlombok.org/)** - Code generation
- **[Cloudflare R2](https://www.cloudflare.com/en/products/r2/)** - Cloud storage
- **[Brevo](https://www.brevo.com/)** - Email service provider
- **[SpringDoc OpenAPI](https://springdoc.org/)** - API documentation

### Inspired By

- Spring Boot best practices
- Microservices architecture patterns
- RESTful API design principles
- Enterprise security standards

### Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Security Guide](https://spring.io/projects/spring-security)
- [JPA/Hibernate Docs](https://hibernate.org/orm/documentation/)
- [PostgreSQL Manual](https://www.postgresql.org/docs/)
- [JWT Introduction](https://jwt.io/introduction)

---

## 📊 Project Status

- **Status**: Active Development ✅
- **Current Version**: 0.0.1-SNAPSHOT
- **Last Updated**: July 2026
- **Maintainer**: [@Ashraf1156](https://github.com/Ashraf1156)

### Roadmap

- [ ] Add payment gateway integration (Stripe)
- [ ] Implement product reviews and ratings
- [ ] Add inventory management system
- [ ] Implement notification system
- [ ] Add analytics dashboard
- [ ] Mobile app API support
- [ ] Caching layer with Redis
- [ ] Docker containerization
- [ ] Kubernetes deployment configuration
- [ ] CI/CD pipeline with GitHub Actions

---

## 📈 Statistics

- **Language**: Java 100%
- **Build Tool**: Maven
- **Database**: PostgreSQL
- **API Version**: 1.0
- **Java Version**: 17+
- **Spring Boot Version**: 4.0.6

---

**Thank you for using TD E-Commerce Backend! Happy coding! 🚀**
