# Spring Boot MongoDB User CRUD Application Setup Guide

## Overview
This is a complete User CRUD application built with Spring Boot, MongoDB, and Thymeleaf with the following features:
- Create, Read, Update, Delete users
- Password-protected authentication field
- Email validation
- Responsive Bootstrap UI
- Timestamps for created and updated records

## Prerequisites
- Java 21 or higher
- Maven 3.6+
- MongoDB 4.4+ (running locally or remotely)

## Project Structure
```
src/main/java/com/learning/springMongoUserCrud/
├── controller/
│   └── UserController.java       # REST controller handling user routes
├── model/
│   └── User.java                 # User entity (MongoDB document)
├── repository/
│   └── UserRepository.java       # MongoDB repository interface
├── service/
│   └── UserService.java          # Business logic layer
└── SpringMongoUserCrudApplication.java  # Main application class

src/main/resources/
├── application.properties        # Application configuration
└── templates/
    ├── index.html               # Home page
    └── user/
        ├── list.html            # List all users
        ├── create.html          # Create new user form
        ├── edit.html            # Edit user form
        └── view.html            # View user details
```

## Step 1: MongoDB Setup

### Option A: Install MongoDB Locally (Windows)
1. Download MongoDB Community Edition from: https://www.mongodb.com/try/download/community
2. Run the installer and follow the setup wizard
3. MongoDB will be installed at: `C:\Program Files\MongoDB\Server\<version>`
4. To start MongoDB:
   - Go to Services and start "MongoDB Server" OR
   - Open Command Prompt and run:
     ```bash
     "C:\Program Files\MongoDB\Server\5.0\bin\mongod.exe" --dbpath "C:\data\db"
     ```
5. To verify MongoDB is running:
   ```bash
   "C:\Program Files\MongoDB\Server\5.0\bin\mongo.exe"
   ```

### Option B: Use Docker (Recommended)
If you have Docker installed:
```bash
docker run --name mongo-container -d -p 27017:27017 mongo:latest
```

### Option C: MongoDB Atlas (Cloud)
1. Create a free account at: https://www.mongodb.com/cloud/atlas
2. Create a cluster
3. Update `spring.data.mongodb.uri` in application.properties with your connection string

## Step 2: Build and Run the Application

### Using Maven:
```bash
cd C:\Users\Admin\Downloads\springMongoUserCrud\springMongoUserCrud

# Clean and install dependencies
mvn clean install

# Run the application
mvn spring-boot:run
```

### Using IDE (IntelliJ IDEA/Eclipse):
1. Open the project as Maven project
2. Maven will automatically download dependencies
3. Right-click on `SpringMongoUserCrudApplication.java` → Run As → Java Application

## Step 3: Access the Application

Once the application is running:
- **Home Page**: http://localhost:8082/
- **User Management**: http://localhost:8082/users
- **Create User**: http://localhost:8082/users/create

## API Endpoints

### View All Users
- **Route**: `GET /users`
- **Returns**: List of all users with action buttons

### View Create User Form
- **Route**: `GET /users/create`
- **Returns**: Form to create a new user

### Create User
- **Route**: `POST /users/create`
- **Parameters**: name, email, password, phone, address
- **Validation**: Email must be valid and unique

### View User Details
- **Route**: `GET /users/view/{id}`
- **Returns**: User details page

### View Edit Form
- **Route**: `GET /users/edit/{id}`
- **Returns**: Edit form pre-filled with current user data

### Update User
- **Route**: `POST /users/edit/{id}`
- **Parameters**: name, email, password, phone, address

### Delete User
- **Route**: `GET /users/delete/{id}`
- **Action**: Deletes the user and redirects to list

## User Model
```json
{
  "id": "MongoDB ObjectId",
  "name": "Full Name",
  "email": "user@example.com",
  "password": "encrypted_password",
  "phone": "1234567890",
  "address": "User Address",
  "createdAt": "Timestamp in milliseconds",
  "updatedAt": "Timestamp in milliseconds"
}
```

## Configuration
The application is configured in `src/main/resources/application.properties`:
```properties
spring.application.name=springMongoUserCrud
server.port=8082

# MongoDB Configuration
spring.data.mongodb.uri=mongodb://localhost:27017/userCrudDb
spring.data.mongodb.database=userCrudDb
spring.data.mongodb.auto-index-creation=true

# Thymeleaf Configuration
spring.thymeleaf.cache=false
spring.thymeleaf.mode=HTML
```

## Dependencies
- **Spring Boot Starter Data MongoDB**: MongoDB integration
- **Spring Boot Starter Thymeleaf**: Server-side template engine
- **Spring Boot Starter Validation**: Bean validation
- **Spring Boot Starter Web MVC**: Web application support
- **Lombok**: Reduces boilerplate code (getter/setter generation)
- **Bootstrap 5**: Responsive UI framework

## Features Implemented
✓ CRUD Operations (Create, Read, Update, Delete)
✓ Form Validation (Email validation, Required fields)
✓ Password Field for Authentication
✓ Unique Email Constraint
✓ Timestamp Tracking (Created/Updated)
✓ Responsive Bootstrap UI
✓ Error Handling and Messages
✓ View User Details
✓ Soft Delete Confirmation

## Troubleshooting

### MongoDB Connection Failed
- Ensure MongoDB is running
- Check if the URI in application.properties is correct
- Verify firewall allows MongoDB port (27017)

### Dependencies Not Downloading
```bash
mvn clean install -U
```

### Port 8082 Already in Use
Change the port in application.properties:
```properties
server.port=8083
```

## Future Enhancements
- Password hashing with BCrypt
- User authentication/login
- Role-based access control
- Search and filter functionality
- Pagination
- Export to CSV/PDF
- Email notifications
- Two-factor authentication

## Support
For issues or questions, check the MongoDB documentation:
https://docs.mongodb.com/
https://spring.io/projects/spring-data-mongodb
