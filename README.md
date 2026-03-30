# 🚗 CarDeals - Spring Boot Car Portal

A modern Spring Boot web application for browsing, bidding, and managing car listings. Built with Spring Security, Hibernate ORM, and JSP templates.

## 📋 Features

- **Car Listings**: Browse all available cars with details (make, model, price, registration year)
- **Search Functionality**: Search for specific cars
- **User Authentication**: Secure login system with role-based access control
- **Car Bidding**: Registered users can place bids on cars
- **Admin Dashboard**: Administrators can manage cars and users
- **Responsive Design**: Clean, modern UI with responsive layout
- **H2 Database**: In-memory database for easy testing and development

## 🛠️ Technologies Used

- **Backend**: Spring Boot 2.6.2
- **Framework**: Spring Security, Spring Data JPA, Hibernate 5.6.3
- **Database**: H2 (in-memory)
- **View Layer**: JSP (JavaServer Pages)
- **Frontend**: HTML5, CSS3, JavaScript
- **Build Tool**: Maven 3.x
- **Java Version**: 1.8+ (tested with Java 21)

## 📦 Project Structure

```
springboot_car_portal/
├── src/main/java/com/lithan/ac/springboot_car_portal_demo/
│   ├── SpringbootCarPortalDemoApplication.java    # Main application class
│   ├── DataInitializer.java                        # Sample data loader
│   ├── controller/
│   │   ├── CarController.java                      # Car-related endpoints
│   │   └── LoginController.java                    # Authentication endpoints
│   ├── daos/
│   │   ├── CarRepository.java
│   │   ├── BidRepository.java
│   │   ├── UserRepository.java
│   │   └── RoleRepository.java
│   ├── entities/
│   │   ├── Car.java
│   │   ├── CarBidding.java
│   │   ├── User.java
│   │   └── Role.java
│   ├── security/
│   │   ├── SecurityConfig.java                     # Security configuration
│   │   └── UserDetailsServiceImpl.java              # Custom user details service
│   └── services/
│       ├── CarService.java
│       ├── BidService.java
│       └── UserService.java
├── src/main/resources/
│   ├── application.properties                      # Application configuration
│   └── log4j2.xml                                  # Logging configuration
├── src/main/webapp/WEB-INF/views/
│   ├── cars.jsp                                    # Car listing page
│   ├── car_detail.jsp                              # Car details page
│   ├── new_car.jsp                                 # Add new car form
│   ├── login.jsp                                   # Login page
│   ├── new_user.jsp                                # User registration page
│   ├── header.jsp                                  # Common header
│   └── footer.jsp                                  # Common footer
├── pom.xml                                         # Maven dependencies
└── README.md                                       # This file
```

## 🚀 Getting Started

### Prerequisites

- JDK 8 or higher (Java 21+ recommended)
- Maven 3.6.0 or higher
- Modern web browser

### Installation

1. **Clone or navigate to the project**

   ```bash
   cd d:\Documents\JISC Campus\Module\ 7\Project\springboot_car_portal
   ```

2. **Build the project**

   ```bash
   mvn clean package -DskipTests
   ```

3. **Run the application**

   ```bash
   java -jar target/springboot_car_portal_demo-0.0.1-SNAPSHOT.jar
   ```

   Or alternatively:

   ```bash
   mvn spring-boot:run
   ```

The application will start on **http://localhost:8084**

## 🌐 Accessing the Application

### Main URLs

| URL                              | Description                           |
| -------------------------------- | ------------------------------------- |
| http://localhost:8084/cars       | Car listing (public)                  |
| http://localhost:8084/car_detail | View car details (public)             |
| http://localhost:8084/search     | Search cars (public)                  |
| http://localhost:8084/login      | User login                            |
| http://localhost:8084/new_user   | User registration                     |
| http://localhost:8084/new_car    | Add new car (requires authentication) |
| http://localhost:8084/h2-console | H2 Database console                   |

## 📊 Sample Data

The application comes pre-loaded with 6 sample cars:

| Make          | Model   | Price   | Year |
| ------------- | ------- | ------- | ---- |
| Toyota        | Corolla | $15,000 | 2020 |
| Honda         | Civic   | $18,000 | 2021 |
| Ford          | Focus   | $12,000 | 2019 |
| BMW           | X5      | $45,000 | 2022 |
| Mercedes-Benz | C-Class | $40,000 | 2021 |
| Audi          | A4      | $35,000 | 2020 |

## 🔐 Security & Roles

### Available Roles

- **Users**: Can view cars and place bids
- **Administrator**: Full access to all features including user and car management

### Security Configuration

- Form-based login with CSRF protection
- Password encoding using BCrypt
- Role-based access control on sensitive endpoints
- Public access to car browsing and search

### Default Access

- Car listing and search: **Public access** (no login required)
- Adding/editing cars: **Authenticated users only**
- User management: **Administrator only**

## ⚙️ Configuration

### Database Configuration

Located in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:h2:mem:carportal_db
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=create-drop
```

### Server Port

The application runs on port **8084** by default. To change it, modify `application.properties`:

```properties
server.port=8084
```

### Logging

Configured via `log4j2.xml`. Set log levels for different packages as needed.

## 🗄️ H2 Database Console

Access the embedded H2 database console at: **http://localhost:8084/h2-console**

- **JDBC URL**: `jdbc:h2:mem:carportal_db`
- **Username**: `sa`
- **Password**: (leave empty)

## 🐛 Troubleshooting

### Port Already in Use

If port 8084 is already in use, change it in `application.properties` or use:

```bash
java -jar target/springboot_car_portal_demo-0.0.1-SNAPSHOT.jar --server.port=8085
```

### Build Fails

- Ensure Maven is installed: `mvn --version`
- Clear Maven cache: `mvn clean`
- Update dependencies: `mvn dependency:resolve`

### Multiple SLF4J Bindings Warning

This is a non-critical warning due to having both logback and log4j2 in the classpath. The application will still run correctly.

### Cannot Access Application

- Verify the application is running (check terminal output for "Started ... in X seconds")
- Ensure port 8084 is accessible
- Try accessing http://localhost:8084 directly

## 📝 API Endpoints

### Car Endpoints

- `GET /cars` - List all cars
- `GET /car_detail?id={id}` - Get car details
- `POST /cars` - Add new car (authenticated)
- `PUT /cars` - Update car (authenticated)
- `DELETE /delete?id={id}` - Delete car (admin only)
- `GET /search` - Search cars

### User Endpoints

- `GET /login` - Login page
- `POST /login` - Process login
- `GET /new_user` - Registration page
- `POST /new_user` - Create new user
- `GET /users` - List all users (admin only)

## 🔧 Development

### Adding New Features

1. Create entity class in `entities/` package
2. Create repository interface extending `JpaRepository`
3. Create service class in `services/` package
4. Create controller methods in `controller/` package
5. Create JSP view templates in `webapp/WEB-INF/views/`

### Database Schema

Tables are automatically generated from entity classes using Hibernate ORM:

- `car` - Car listings
- `car_user` - User accounts
- `role` - User roles
- `user_role` - User-role mapping
- `car_bidding` - Bid records

## 📄 License

This is a demo project for educational purposes. All rights reserved © 2021.

## 👤 Author

Created as part of JISC Campus Module 7 Project.

## 📞 Support

For issues or questions:

1. Check the troubleshooting section
2. Review application logs in the terminal
3. Check H2 console for database state
4. Verify all dependencies are correctly installed

---

**Last Updated**: April 27, 2022
