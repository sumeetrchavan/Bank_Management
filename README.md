# Bank Management System

A full-stack web application for managing bank customers and their accounts, built with Spring Boot backend and React frontend.

## 🏗️ Architecture

- **Backend**: Java Spring Boot with layered architecture (Controller, Service, Repository)
- **Frontend**: React.js with Material-UI components
- **Database**: MySQL with JPA/Hibernate
- **API Documentation**: Swagger/OpenAPI
- **Build Tools**: Maven (Backend), npm (Frontend)

## 🚀 Features

### Backend Features
- ✅ RESTful APIs for CRUD operations on customers
- ✅ Layered architecture with proper separation of concerns
- ✅ Input validation with javax.validation
- ✅ Global exception handling with @ControllerAdvice
- ✅ Swagger API documentation
- ✅ CORS configuration for frontend access
- ✅ MySQL database integration with JPA
- ✅ Comprehensive error handling

### Frontend Features
- ✅ Modern React.js with functional components and hooks
- ✅ Material-UI for beautiful and responsive design
- ✅ Complete CRUD operations (Create, Read, Update, Delete)
- ✅ Form validation and error handling
- ✅ Loading states and user feedback
- ✅ Responsive design for all screen sizes
- ✅ React Router for navigation
- ✅ Axios for API communication

## 📁 Project Structure

```
Bank Management/
├── backend/                 # Spring Boot Backend
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/bankmanagement/
│   │   │   │   ├── controller/     # REST Controllers
│   │   │   │   ├── service/        # Business Logic
│   │   │   │   ├── repository/     # Data Access Layer
│   │   │   │   ├── model/          # JPA Entities
│   │   │   │   ├── dto/            # Data Transfer Objects
│   │   │   │   ├── exception/      # Exception Handling
│   │   │   │   └── config/         # Configuration
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   └── pom.xml
├── frontend/                # React Frontend
│   ├── public/
│   ├── src/
│   │   ├── components/      # React Components
│   │   ├── services/        # API Services
│   │   ├── App.js
│   │   └── index.js
│   └── package.json
└── README.md
```

## 🛠️ Prerequisites

Before running this application, make sure you have the following installed:

- **Java 11** or higher
- **Maven 3.6** or higher
- **Node.js 14** or higher
- **npm** or **yarn**
- **MySQL 8.0** or higher

## 📦 Installation & Setup

### 1. Clone the Repository

```bash
git clone <repository-url>
cd Bank-Management
```

### 2. Database Setup

1. Start MySQL server
2. Create a database (optional - will be created automatically)
3. Update database credentials in `backend/src/main/resources/application.properties` if needed

### 3. Backend Setup

```bash
cd backend

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

**API Documentation**: Visit `http://localhost:8080/swagger-ui/` for Swagger documentation

### 4. Frontend Setup

```bash
cd frontend

# Install dependencies
npm install

# Start the development server
npm start
```

The frontend will start on `http://localhost:3000`

## 🎯 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/customers` | Get all customers |
| GET | `/api/customers/{id}` | Get customer by ID |
| POST | `/api/customers` | Create new customer |
| PUT | `/api/customers/{id}` | Update customer |
| DELETE | `/api/customers/{id}` | Delete customer |
| GET | `/api/customers/account-type/{type}` | Get customers by account type |

## 📊 Customer Model

```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "accountType": "SAVINGS",
  "balance": 5000.00,
  "createdAt": "2024-01-15T10:30:00"
}
```

**Account Types**: SAVINGS, CHECKING, BUSINESS

## 🔧 Configuration

### Backend Configuration

Update `backend/src/main/resources/application.properties`:

```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/bank_management
spring.datasource.username=your_username
spring.datasource.password=your_password

# Server Configuration
server.port=8080
```

### Frontend Configuration

Update API base URL in `frontend/src/services/api.js` if needed:

```javascript
const API_BASE_URL = 'http://localhost:8080/api';
```

## 🧪 Testing

### Backend Testing

```bash
cd backend
mvn test
```

### Frontend Testing

```bash
cd frontend
npm test
```

## 🚀 Deployment

### Backend Deployment

```bash
cd backend
mvn clean package
java -jar target/bank-management-system-0.0.1-SNAPSHOT.jar
```

### Frontend Deployment

```bash
cd frontend
npm run build
# Deploy the build folder to your web server
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🆘 Support

If you encounter any issues or have questions:

1. Check the [Issues](https://github.com/your-repo/issues) page
2. Create a new issue with detailed information
3. Contact the development team

## 🎉 Acknowledgments

- Spring Boot team for the excellent framework
- React team for the amazing frontend library
- Material-UI team for the beautiful components
- MySQL team for the reliable database

---

**Happy Coding! 🚀** 